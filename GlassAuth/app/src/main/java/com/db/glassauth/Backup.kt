package com.db.glassauth

import android.util.Base64
import org.json.JSONArray
import org.json.JSONObject
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec

internal class BackupException(message: String) : Exception(message)

/**
 * 备份格式（自己定义的，文件本身就是一段 JSON）：
 *
 * {
 *   "format": "glassauth-backup", "version": 1,
 *   "kdf": "PBKDF2-HMAC-SHA256", "iterations": 120000,
 *   "cipher": "AES-256-GCM",
 *   "salt": "base64", "iv": "base64", "data": tr("base64(AES-GCM(明文JSON))")
 * }
 *
 * 明文里才是账户数组。密码错 / 文件被改过，GCM 校验会失败，直接报错，不会解出错数据。
 */
internal object Backup {

    private const val ITERATIONS = 120_000
    private const val FORMAT = "glassauth-backup"

    fun exportJson(accounts: List<Account>, password: String): String {
        val array = JSONArray()
        accounts.forEach { a ->
            array.put(
                JSONObject().apply {
                    put("issuer", a.issuer)
                    put("account", a.account)
                    put("secret", a.secret)
                    put("digits", a.digits)
                    put("period", a.period)
                    put("type", a.type)
                    put("algorithm", a.algorithm)
                    put("counter", a.counter)
                    put("pin", a.pin)
                }
            )
        }
        val payload = JSONObject().apply {
            put("format", "glassauth-accounts")
            put("version", 1)
            put("exportedAt", System.currentTimeMillis())
            put("accounts", array)
        }.toString(2)

        val salt = ByteArray(16).also { SecureRandom().nextBytes(it) }
        val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
        val key = deriveKey(password, salt, ITERATIONS)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, SecretKeySpec(key, "AES"), GCMParameterSpec(128, iv))
        val encrypted = cipher.doFinal(payload.toByteArray(Charsets.UTF_8))

        return JSONObject().apply {
            put("format", FORMAT)
            put("version", 1)
            put("kdf", "PBKDF2-HMAC-SHA256")
            put("iterations", ITERATIONS)
            put("cipher", "AES-256-GCM")
            put("salt", Base64.encodeToString(salt, Base64.NO_WRAP))
            put("iv", Base64.encodeToString(iv, Base64.NO_WRAP))
            put("data", Base64.encodeToString(encrypted, Base64.NO_WRAP))
        }.toString(2)
    }

    fun importJson(text: String, password: String): List<Account> {
        val envelope = runCatching { JSONObject(text) }.getOrElse {
            throw BackupException(S("s056"))
        }
        if (envelope.optString("format") != FORMAT) {
            throw BackupException(S("s057"))
        }
        val salt = Base64.decode(envelope.getString("salt"), Base64.NO_WRAP)
        val iv = Base64.decode(envelope.getString("iv"), Base64.NO_WRAP)
        val data = Base64.decode(envelope.getString("data"), Base64.NO_WRAP)
        val iterations = envelope.optInt("iterations", ITERATIONS)

        val key = deriveKey(password, salt, iterations)
        val plain = try {
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(Cipher.DECRYPT_MODE, SecretKeySpec(key, "AES"), GCMParameterSpec(128, iv))
            cipher.doFinal(data)
        } catch (e: Exception) {
            throw BackupException(S("s058"))
        }

        val payload = runCatching { JSONObject(String(plain, Charsets.UTF_8)) }.getOrElse {
            throw BackupException(S("s059"))
        }
        val array = payload.optJSONArray("accounts") ?: throw BackupException(S("s060"))
        val result = ArrayList<Account>(array.length())
        for (i in 0 until array.length()) {
            val item = array.optJSONObject(i) ?: continue
            val secret = item.optString("secret")
            val type = item.optString("type").takeIf { it in KNOWN_TYPES } ?: TYPE_TOTP
            // MOTP 的密钥是十六进制，本来就过不了 base32 校验，单独放过
            if (type != TYPE_MOTP && !isBase32(secret)) continue
            if (secret.isBlank()) continue
            result.add(
                Account(
                    id = System.currentTimeMillis() + i,
                    issuer = item.optString("issuer").ifBlank { S("s010") },
                    account = item.optString("account").ifBlank { S("s011") },
                    secret = secret.uppercase(),
                    digits = item.optInt("digits", 6),
                    period = item.optInt("period", 30),
                    type = type,
                    algorithm = when (item.optString("algorithm").uppercase()) {
                        "SHA256" -> ALG_SHA256
                        "SHA512" -> ALG_SHA512
                        else -> ALG_SHA1
                    },
                    counter = item.optLong("counter", 0L),
                    pin = item.optString("pin")
                )
            )
        }
        if (result.isEmpty()) throw BackupException(S("s061"))
        return result
    }

    private fun deriveKey(password: String, salt: ByteArray, iterations: Int): ByteArray {
        val spec = PBEKeySpec(password.toCharArray(), salt, iterations, 256)
        val factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
        return factory.generateSecret(spec).encoded
    }
}