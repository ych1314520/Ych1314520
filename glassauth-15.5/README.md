# 身份验证器 玻璃版 15.5（反编译源码）

原 App：`com.db.glassauth`　版本 15.5（versionCode 147）　minSdk 26 / targetSdk 36
APK 大小 11MB，取自用户提供安装包 `身份验证器 玻璃版_15.5.apk`。

## 这是什么

APK 里没有原始工程，只有编译后的 dex。这里的 Java 是用 **jadx 1.5.1** 反编译出来的结果，
包名按原样恢复为 `com.db.glassauth`，可直接阅读逻辑。

## 目录

- `src/com/db/glassauth/`：App 自己的 79 个 Java 文件（界面、账号、备份、PIN 等）
- `AndroidManifest.xml`：反编译出的清单（权限、组件、版本号齐全）
- 第三方库（androidx、kotlin、zxing、kyant/backdrop 玻璃效果库）没有放进来

## 注意

- 反编译产物，**不能直接丢进 Android Studio 编译**：没有 Gradle 脚本、没有资源二进制、变量名有丢失。
- 想重新编译需要自己重建 Gradle 工程、补 `res/`、把 kyant/backdrop 等依赖按坐标引入。
- 仅用于阅读和学习，版权归原作者。
