# Glass Auth Demo · 授权端

一个纯前端的 OAuth 授权页，作为 `glass-auth` 项目的授权端示例，托管在 GitHub Pages。

## 地址

https://ych1314520.github.io/Ych1314520/glass-auth/demo/

## 请求参数

| 参数 | 说明 |
| --- | --- |
| client_id | 应用标识，会写进令牌的 aud |
| redirect_uri | 回跳地址，默认 glassdemo://callback |
| state | 随机串，回跳时原样带回 |
| app_name | 授权页上显示的应用名 |

## 回跳

同意后跳转：redirect_uri?token=<payload>.<signature>&state=<state>

取消后跳转：redirect_uri?error=access_denied&state=<state>

令牌结构：base64url(JSON payload) 加句点加 base64url(HMAC-SHA256(payload, APPID))，用 Web Crypto 在浏览器里算。

## 文件

只有 index.html 一个文件，无构建、无依赖、无后端。
