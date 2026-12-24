<div align="center">

<img src="icon.png" width="132" alt="GlassAuth" />

# 玻璃身份验证器 · GlassAuth

**一个纯离线的安卓两步验证器（2FA / OTP），界面是液态玻璃风格。**

<img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?style=flat-square" />
<img src="https://img.shields.io/badge/version-15.5-0A84FF?style=flat-square" />
<img src="https://img.shields.io/badge/size-11.2%20MB-8A9099?style=flat-square" />
<img src="https://img.shields.io/badge/offline-100%25-34C759?style=flat-square" />

<a href="https://github.com/ych1314520/Ych1314520/releases/download/glass-auth-v15.5/GlassAuth-15.5.apk"><img src="assets/download.svg" width="16" height="16" alt="" valign="middle"> 下载 APK</a> ·
<a href="../../issues"><img src="assets/issue.svg" width="16" height="16" alt="" valign="middle"> 反馈问题</a> ·
<a href="#版本记录"><img src="assets/changelog.svg" width="16" height="16" alt="" valign="middle"> 版本记录</a>

</div>

---

## 这是什么

手机上的验证码工具。给 GitHub、Google、微软、Steam、银行这些开了两步验证的账号生成 6 位/8 位动态码，一分钟（或 30 秒）一换。

跟别的验证器比，它的两点不一样：

1. **界面是液态玻璃**：半透明玻璃卡片、真实模糊、边缘折射，不是画上去的假渐变。
2. **认证类型比常见的那几个多**：除了标准 TOTP / HOTP，还支持 Steam Guard、mOTP、Yandex 这几种「别的验证器多数不认」的类型。

全程离线：密钥只存在手机本地，没有任何联网请求，也没有账号、没有云同步。

---

## 个人说明

> 这个 App 是我自己写着用的，顺手放出来。
>
> 我不做数据生意——它没有任何上报、统计、崩溃收集，装上之后把网断掉照样能用全部功能。
> 代码和安装包都在这个账号下。有问题开 issue，或者发邮件：[3797197884@qq.com](mailto:3797197884@qq.com) · [a3236947@outlook.com](mailto:a3236947@outlook.com)。
>
> —— [@ych1314520](https://github.com/ych1314520)

---

## 功能

### 认证类型（五种）

| 类型 | 说明 |
| --- | --- |
| **TOTP** | 标准基于时间，默认 30 秒一换，6 位或 8 位 |
| **HOTP** | 计数器式，点一次计数器加一，服务端也是用一次算一次 |
| **Steam Guard** | 算法和 Steam 一致，5 位字母码，可直接导入 Steam 客户端 |
| **mOTP** | PIN 参与运算，10 秒一换，多数第三方验证器不支持 |
| **Yandex** | 带 PIN 的密钥，映射成 8 个小写字母 |

### 算法与参数

- 哈希：**SHA-1 / SHA-256 / SHA-512**，摘要统一走 WebCrypto（老的 WebView 环境下走纯 JS 兜底）
- 位数：6 位 / 8 位
- 周期：默认 30 秒，可改
- 计数器式：63 位截断取模，超出 JS 双精度所以内部用 BigInteger 处理
- mOTP 用的 MD5 是纯 JS 实现（WebCrypto 压根没有 MD5）

### 导入导出

- **扫码导入**：相机扫 otpauth:// 二维码，自动识别类型
- **手动添加**：填密钥、发行方、账号，选类型/位数/周期/哈希
- **明文导出**：导出成表格文本，带「类型 / 发行方 / 账号 / 密钥 / 位数 / 周期 / 哈希 / 计数器」列
- **导出后可再导入**：导出的内容能直接贴回本应用，也认 Aegis 的格式
- **Java 单文件导出**：给一份可直接 `javac` 编译的脚本，脱离 App 自己算码

### 安全

- **指纹 / 面容解锁**（`USE_BIOMETRIC`），锁屏后进不来
- 密钥只在本机，**无网络权限**
- 导出提醒：明文导出的是未加密密钥，用完请删掉，别放网盘或聊天记录里

### 界面

- 液态玻璃卡片、玻璃按钮、玻璃弹层，真实背景模糊 + 边缘折射
- 点一下验证码即复制，带振动反馈
- 支持深浅色

---

## 安装

1. 下载 [`GlassAuth-15.5.apk`](https://github.com/ych1314520/Ych1314520/releases/download/glass-auth-v15.5/GlassAuth-15.5.apk)
2. 允许「安装未知来源应用」
3. 装完首次打开，添加第一个账户

> 系统要求：Android 8.0（API 26）及以上；
> 架构：arm64-v8a / armeabi-v7a；
> 目标版本：Android 16（API 36）。

## 权限说明

| 权限 | 用途 |
| --- | --- |
| `CAMERA` | 扫二维码导入密钥，只有扫码时调用 |
| `VIBRATE` | 复制、切换、解锁的触感反馈 |
| `USE_BIOMETRIC` / `USE_FINGERPRINT` | 指纹或面容解锁 App |

没有网络权限，没有存储权限，没有读取通讯录/短信。

---

## 使用

**加第一个账户**

- 有二维码：点「扫码」→ 对着网站的二维码 → 自动识别类型和参数 → 保存
- 没二维码：点「手动」→ 填发行方、账号、密钥（Base32），选 TOTP/HOTP/Steam/mOTP/Yandex → 保存

**日常用**

- 打开就是验证码列表，点一下数字复制
- 倒计时圈走完自动刷新；HOTP 需要点一次「下一个」
- 开了指纹的话，进 App 先按一下指纹

**换手机**

- 旧机：「导出」→ 明文导出（表格文本或 Java 脚本）
- 新机：「手动」逐条加，或者按导出内容导回去
- 导完把那份明文删掉

---

## 版本记录

### 15.5（当前）

- 五种认证类型齐全：TOTP / HOTP / Steam / mOTP / Yandex
- 明文导出 + Java 单文件导出
- 指纹解锁、扫码导入、玻璃 UI

---

## 说明

- 这是个人项目，不是商业产品，没有客服。
- **源码暂未放在本仓库**，这里目前提供的是安装包与文档；要源码可以开 issue 说一声。
- 没有选开源许可证（LICENSE 待定）。

<div align="center">

Made by [@ych1314520](https://github.com/ych1314520) · 联系：[3797197884@qq.com](mailto:3797197884@qq.com) · [a3239136947@outlook.com](mailto:a3239136947@outlook.com) · [a3236947@outlook.com](mailto:a3236947@outlook.com)

</div>
