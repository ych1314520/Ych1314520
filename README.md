<div align="center">

<img src="https://ych1314520.github.io/Ych1314520/banner.svg?v=10" alt="ych1314520" width="880" height="260" />

![visitors](https://komarev.com/ghpvc/?username=ych1314520&label=visitors&color=2fa85c&style=flat-square)

</div>

# ych1314520 · Android 液态玻璃 UI 与自用工具集

Android / Kotlin / Jetpack Compose 写的液态玻璃（Liquid Glass）组件、iOS 风格图标包、Shizuku 特权工具与单文件网页小工具。

<p><sub>关键词 Keywords：Android · Kotlin · Jetpack Compose · Liquid Glass · 液态玻璃 · 玻璃拟态 Glassmorphism · 毛玻璃 Blur · 图标包 Icon Pack · APK · Shizuku · ADB · Root · KernelSU · GitHub Actions · GitHub Pages · HTML · CSS · JavaScript · WebView · TOTP · 2FA · 身份验证器 · 组件库 UI Components</sub></p>


<div align="center">

<img src="https://ych1314520.github.io/Ych1314520/birthday.svg" alt="生日天数" width="460" height="150" />

</div>


## 这里面是什么

自己写着玩的小应用和小工具，基本都是单文件网页，打开就能用，不依赖后端。

| 入口 | 说明 |
| --- | --- |
| [`rjyz/`](https://ych1314520.github.io/Ych1314520/rjyz/) | 滑块行为校验页：拖到最右侧、松手转圈判定、给出风险分与票据 |
| `Py.html` / `push.html` / `ucunn.html` | 零散的小页面 |
| `bfq.html` / `eixnd.html` / `js杨.html` / `一.html` | 较早的实验页面 |
| [iOS 26 图标包（APK）](https://ych1314520.github.io/Ych1314520/ios26.Android.APK) | Android 图标包，31.1 MB：iOS 26 液态玻璃 / 圆角 squircle 风格，1010 张图标、覆盖 1318 个应用；配 Nova、Lawnchair 等启动器用 |
| [`glass-auth/`](https://github.com/ych1314520/Ych1314520/tree/main/glass-auth) | 玻璃身份验证器（Android APK 15.5）：纯离线两步验证器，TOTP / HOTP / Steam / mOTP / Yandex 五种都支持，液态玻璃界面，11.2 MB |

## 玻璃身份验证器（Android 版 15.5）

纯离线的两步验证器，界面是液态玻璃。五种认证类型：TOTP、HOTP、Steam Guard、mOTP、Yandex；支持扫码导入、明文导出、指纹解锁。没有任何网络请求，密钥只存本机。

- 项目页与说明：[`glass-auth/`](https://github.com/ych1314520/Ych1314520/tree/main/glass-auth)
- 直接下载：[GlassAuth-15.5.apk](https://github.com/ych1314520/Ych1314520/releases/download/glass-auth-v15.5/GlassAuth-15.5.apk)

## iOS 26 风格图标包（Android 版 v1.0）

把 iOS 26 那套液态玻璃 + 圆角方块（squircle）的观感搬到 Android 桌面。它是**图标包 APK**，不是普通 App，要在支持第三方图标包的启动器里启用才会生效。

**下载**（31.1 MB）

| 线路 | 地址 | 说明 |
| --- | --- | --- |
| 主 · Pages 直链（永久） | [ych1314520.github.io/Ych1314520/ios26.Android.APK](https://ych1314520.github.io/Ych1314520/ios26.Android.APK) | 文件就在本仓库里，没有签名过期、没有 302，只要仓库在就一直能下 |
| 备 · CDN 直链 | [aka.doubaocdn.com/s/VoykEdcHcJ](https://aka.doubaocdn.com/s/VoykEdcHcJ) | 点了直接下，不跳 GitHub；国内速度通常更快 |
| 备 · Releases 原链 | [Releases v1.0 附件](https://github.com/ych1314520/Ych1314520/releases/download/v1.0/ios.26.Android.APK) | 会 302 跳到 GitHub 存储的临时签名地址（约 1 小时有效，但每次访问会重新签发） |

三条约到的都是同一个文件，sha256：`28ff07fcbccc95eacfd110d56959fe38110530a74f5ec9475db12f7809e679e0`

**怎么用**

1. 先装一个支持第三方图标包的启动器：Nova、Lawnchair、Niagara、Smart Launcher、Action、ADW、Apex 都可以；三星 One UI、OPPO ColorOS、OnePlus Launcher 也能识别，部分机型需要手动指定
2. 装这个 APK（系统提示「未知来源」时允许一次）
3. 打开启动器设置 → 外观 / 图标包 → 选「iOS26」（包名 `com.example.myiconpack`）
4. 没马上生效就重启一次启动器

**说明**

- 要求 Android 6.0 及以上（minSdk 23，targetSdk 35）
- 个人折腾用，不上架应用商店，不商用、不倒卖
- 图标涉及第三方品牌，如侵权请联系下架
- 覆盖情况是从 APK 里读出来的：`appfilter.xml` 有 1987 条组件映射、对应 1318 个包名，图片资源 1010 张 PNG。包里同时定义了 `iconback` / `iconmask` / `iconupon`，没进映射的 App 走统一底板与遮罩，观感取决于启动器怎么处理
- 图标本身不是 Apple 官方素材，是 iOS 26 风格的改制版本；第三方标志归各自所有者


## 编程语言

![Python](https://img.shields.io/badge/Python-3776AB?style=flat-square&logo=python&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=flat-square&logo=javascript&logoColor=black)
![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?style=flat-square&logo=typescript&logoColor=white)
![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=data:image/svg+xml;base64,PHN2ZyBmaWxsPSIjZmZmZmZmIiB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZpZXdCb3g9IjAgMCAxMjggMTI4Ij48cGF0aCBmaWxsPSIjZmZmZmZmIiBkPSJNNDcuNjE3IDk4LjEycy00Ljc2NyAyLjc3NCAzLjM5NyAzLjcxYzkuODkyIDEuMTMgMTQuOTQ3Ljk2OCAyNS44NDUtMS4wOTIgMCAwIDIuODcxIDEuNzk1IDYuODczIDMuMzUxLTI0LjQzOSAxMC40Ny01NS4zMDgtLjYwNy0zNi4xMTUtNS45Njl6bS0yLjk4OC0xMy42NjVzLTUuMzQ4IDMuOTU5IDIuODIzIDQuODA1YzEwLjU2NyAxLjA5MSAxOC45MSAxLjE4IDMzLjM1NC0xLjYgMCAwIDEuOTkzIDIuMDI1IDUuMTMyIDMuMTMxLTI5LjU0MiA4LjY0LTYyLjQ0Ni42OC00MS4zMDktNi4zMzZ6Ii8%2BPHBhdGggZmlsbD0iI2ZmZmZmZiIgZD0iTTY5LjgwMiA2MS4yNzFjNi4wMjUgNi45MzUtMS41OCAxMy4xNy0xLjU4IDEzLjE3czE1LjI4OS03Ljg5MSA4LjI2OS0xNy43NzdjLTYuNTU5LTkuMjE1LTExLjU4Ny0xMy43OTIgMTUuNjM1LTI5LjU4IDAgLjAwMS00Mi43MzEgMTAuNjctMjIuMzI0IDM0LjE4N3oiLz48cGF0aCBmaWxsPSIjZmZmZmZmIiBkPSJNMTAyLjEyMyAxMDguMjI5czMuNTI5IDIuOTEtMy44ODggNS4xNTljLTE0LjEwMiA0LjI3Mi01OC43MDYgNS41Ni03MS4wOTQuMTcxLTQuNDUxLTEuOTM4IDMuODk5LTQuNjI1IDYuNTI2LTUuMTkyIDIuNzM5LS41OTMgNC4zMDMtLjQ4NSA0LjMwMy0uNDg1LTQuOTUzLTMuNDg3LTMyLjAxMyA2Ljg1LTEzLjc0MyA5LjgxNSA0OS44MjEgOC4wNzYgOTAuODE3LTMuNjM3IDc3Ljg5Ni05LjQ2OHpNNDkuOTEyIDcwLjI5NHMtMjIuNjg2IDUuMzg5LTguMDMzIDcuMzQ4YzYuMTg4LjgyOCAxOC41MTguNjM4IDMwLjAxMS0uMzI2IDkuMzktLjc4OSAxOC44MTMtMi40NzQgMTguODEzLTIuNDc0cy0zLjMwOCAxLjQxOS01LjcwNCAzLjA1M2MtMjMuMDQyIDYuMDYxLTY3LjU0NCAzLjIzOC01NC43MzEtMi45NTggMTAuODMyLTUuMjM5IDE5LjY0NC00LjY0MyAxOS42NDQtNC42NDN6bTQwLjY5NyAyMi43NDdjMjMuNDIxLTEyLjE2NyAxMi41OTEtMjMuODYgNS4wMzItMjIuMjg1LTEuODQ4LjM4NS0yLjY3Ny43Mi0yLjY3Ny43MnMuNjg4LTEuMDc5IDItMS41NDNjMTQuOTUzLTUuMjU1IDI2LjQ1MSAxNS41MDMtNC44MjMgMjMuNzI1IDAtLjAwMi4zNTktLjMyNy40NjgtLjYxN3oiLz48cGF0aCBmaWxsPSIjZmZmZmZmIiBkPSJNNzYuNDkxIDEuNTg3Uzg5LjQ1OSAxNC41NjMgNjQuMTg4IDM0LjUxYy0yMC4yNjYgMTYuMDA2LTQuNjIxIDI1LjEzLS4wMDcgMzUuNTU5LTExLjgzMS0xMC42NzMtMjAuNTA5LTIwLjA3LTE0LjY4OC0yOC44MTVDNTguMDQxIDI4LjQyIDgxLjcyMiAyMi4xOTUgNzYuNDkxIDEuNTg3eiIvPjxwYXRoIGZpbGw9IiNmZmZmZmYiIGQ9Ik01Mi4yMTQgMTI2LjAyMWMyMi40NzYgMS40MzcgNTctLjggNTcuODE3LTExLjQzNiAwIDAtMS41NzEgNC4wMzItMTguNTc3IDcuMjMxLTE5LjE4NiAzLjYxMi00Mi44NTQgMy4xOTEtNTYuODg3Ljg3NCAwIC4wMDEgMi44NzUgMi4zODEgMTcuNjQ3IDMuMzMxeiIvPjwvc3ZnPg%3D%3D&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![Swift](https://img.shields.io/badge/Swift-F05138?style=flat-square&logo=swift&logoColor=white)
![Dart](https://img.shields.io/badge/Dart-0175C2?style=flat-square&logo=dart&logoColor=white)
![Go](https://img.shields.io/badge/Go-00ADD8?style=flat-square&logo=go&logoColor=white)
![Rust](https://img.shields.io/badge/Rust-000000?style=flat-square&logo=rust&logoColor=white)
![C](https://img.shields.io/badge/C-A8B9CC?style=flat-square&logo=c&logoColor=black)
![C++](https://img.shields.io/badge/C++-00599C?style=flat-square&logo=cplusplus&logoColor=white)
![C%23](https://img.shields.io/badge/C%23-512BD4?style=flat-square&logo=dotnet&logoColor=white)
![PHP](https://img.shields.io/badge/PHP-777BB4?style=flat-square&logo=php&logoColor=white)
![Ruby](https://img.shields.io/badge/Ruby-CC342D?style=flat-square&logo=ruby&logoColor=white)
![Lua](https://img.shields.io/badge/Lua-2C2D72?style=flat-square&logo=lua&logoColor=white)
![Shell](https://img.shields.io/badge/Shell-4EAA25?style=flat-square&logo=gnubash&logoColor=white)
![PowerShell](https://img.shields.io/badge/PowerShell-5391FE?style=flat-square&logo=powershell&logoColor=white)
![SQL](https://img.shields.io/badge/SQL-4479A1?style=flat-square&logo=mysql&logoColor=white)
![Assembly](https://img.shields.io/badge/Assembly-6E4C13?style=flat-square&logo=assemblyscript&logoColor=white)
![Solidity](https://img.shields.io/badge/Solidity-363636?style=flat-square&logo=solidity&logoColor=white)

## 前端

![HTML5](https://img.shields.io/badge/HTML5-E34F26?style=flat-square&logo=html5&logoColor=white)
![CSS3](https://img.shields.io/badge/CSS3-1572B6?style=flat-square&logo=css3&logoColor=white)
![Sass](https://img.shields.io/badge/Sass-CC6699?style=flat-square&logo=sass&logoColor=white)
![Tailwind](https://img.shields.io/badge/Tailwind-06B6D4?style=flat-square&logo=tailwindcss&logoColor=white)
![React](https://img.shields.io/badge/React-61DAFB?style=flat-square&logo=react&logoColor=black)
![Vue](https://img.shields.io/badge/Vue-4FC08D?style=flat-square&logo=vuedotjs&logoColor=white)
![Svelte](https://img.shields.io/badge/Svelte-FF3E00?style=flat-square&logo=svelte&logoColor=white)
![Next.js](https://img.shields.io/badge/Next.js-000000?style=flat-square&logo=nextdotjs&logoColor=white)
![Vite](https://img.shields.io/badge/Vite-646CFF?style=flat-square&logo=vite&logoColor=white)
![Three.js](https://img.shields.io/badge/Three.js-000000?style=flat-square&logo=threedotjs&logoColor=white)
![WebGL](https://img.shields.io/badge/WebGL-990000?style=flat-square&logo=webgl&logoColor=white)
![Canvas](https://img.shields.io/badge/Canvas-E34F26?style=flat-square&logo=html5&logoColor=white)
![PWA](https://img.shields.io/badge/PWA-5A0FC8?style=flat-square&logo=pwa&logoColor=white)

## 移动与桌面

![Android](https://img.shields.io/badge/Android-34A853?style=flat-square&logo=android&logoColor=white)
![Flutter](https://img.shields.io/badge/Flutter-02569B?style=flat-square&logo=flutter&logoColor=white)
![React Native](https://img.shields.io/badge/React_Native-61DAFB?style=flat-square&logo=react&logoColor=black)
![Electron](https://img.shields.io/badge/Electron-47848F?style=flat-square&logo=electron&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Compose-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=flat-square&logo=gradle&logoColor=white)
![Shizuku](https://img.shields.io/badge/Shizuku-1B1B1B?style=flat-square&logo=android&logoColor=white)

## 后端与数据

![Node.js](https://img.shields.io/badge/Node.js-339933?style=flat-square&logo=nodedotjs&logoColor=white)
![Express](https://img.shields.io/badge/Express-000000?style=flat-square&logo=express&logoColor=white)
![Django](https://img.shields.io/badge/Django-092E20?style=flat-square&logo=django&logoColor=white)
![Flask](https://img.shields.io/badge/Flask-000000?style=flat-square&logo=flask&logoColor=white)
![FastAPI](https://img.shields.io/badge/FastAPI-009688?style=flat-square&logo=fastapi&logoColor=white)
![Spring](https://img.shields.io/badge/Spring-6DB33F?style=flat-square&logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=flat-square&logo=postgresql&logoColor=white)
![SQLite](https://img.shields.io/badge/SQLite-003B57?style=flat-square&logo=sqlite&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-47A248?style=flat-square&logo=mongodb&logoColor=white)
![Redis](https://img.shields.io/badge/Redis-DC382D?style=flat-square&logo=redis&logoColor=white)
![Nginx](https://img.shields.io/badge/Nginx-009639?style=flat-square&logo=nginx&logoColor=white)

## 工具与平台

![Git](https://img.shields.io/badge/Git-F05032?style=flat-square&logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?style=flat-square&logo=github&logoColor=white)
![Actions](https://img.shields.io/badge/GitHub_Actions-2088FF?style=flat-square&logo=githubactions&logoColor=white)
![Pages](https://img.shields.io/badge/GitHub_Pages-222222?style=flat-square&logo=githubpages&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=flat-square&logo=docker&logoColor=white)
![Kubernetes](https://img.shields.io/badge/Kubernetes-326CE5?style=flat-square&logo=kubernetes&logoColor=white)
![Linux](https://img.shields.io/badge/Linux-FCC624?style=flat-square&logo=linux&logoColor=black)
![VS Code](https://img.shields.io/badge/VS_Code-007ACC?style=flat-square&logo=visualstudiocode&logoColor=white)
![Figma](https://img.shields.io/badge/Figma-F24E1E?style=flat-square&logo=figma&logoColor=white)
![Blender](https://img.shields.io/badge/Blender-F5792A?style=flat-square&logo=blender&logoColor=white)

## 统计

<div align="center">

<img src="https://github-readme-stats.vercel.app/api?username=ych1314520&show_icons=true&hide_border=true&locale=cn&title_color=2fa85c&icon_color=2fa85c" height="150" />
<img src="https://ych1314520.github.io/Ych1314520/langs.svg" height="150" />

</div>
