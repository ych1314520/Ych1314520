# 液态玻璃 · Kotlin(Compose) 源码

全部是 Kotlin 源码，跑在 Jetpack Compose 上。折射、模糊、饱和提亮都是 AGSL RuntimeShader 实时算的，不是画上去的半透明渐变。

底层实现来自开源项目 [Kyant0/AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass)（Apache-2.0，backdrop 库），这些文件是在它的组件之上整理出来的一份可直接抄的包：

| 文件 | 是什么 | 来源 |
| --- | --- | --- |
| `LiquidButton.kt` | 液态玻璃按钮（玻璃胶囊 + 按压形变高光） | 上游原版 |
| `LiquidToggle.kt` | 液态玻璃开关（拖动带阻尼回弹、玻璃药丸滑块） | 上游原版 |
| `LiquidSlider.kt` | 液态玻璃滑块（玻璃轨道 + 折射滑块） | 上游原版 |
| `LiquidBottomTabs.kt` | 底部标签栏（玻璃胶囊 + 选中态玻璃块滑动） | 上游原版 |
| `LiquidBottomTab.kt` | 标签栏的单个 tab | 上游原版 |
| `LiquidGlassCard.kt` | 玻璃卡片（圆角矩形 + 边缘折射） | 上游没有，按同一套 API 写的 |
| `LiquidGlassSearchField.kt` | 玻璃搜索框（胶囊 + 内嵌 BasicTextField） | 上游没有，按同一套 API 写的 |
| `GlassGalleryScreen.kt` | 一屏演示：开关/滑块/按钮/卡片/搜索框/底部标签栏 | 新写 |
| `InteractiveHighlight.kt` | 按压高光着色器（按钮用） | 上游 catalog 工具 |
| `DampedDragAnimation.kt` | 阻尼拖动动画（开关/滑块/标签栏用） | 上游 catalog 工具 |
| `DragGestureInspector.kt` | 拖动手势识别（上面那个的依赖） | 上游 catalog 工具 |

## 依赖

`gradle/libs.versions.toml` 或直接 `build.gradle.kts`：

```kotlin
implementation("io.github.kyant0:backdrop:2.0.2")   // 折射/模糊引擎本体
implementation("io.github.kyant0:shapes:1.2.1")     // Capsule / RoundedRectangle 连续曲率图形
```

Compose 用你工程自己的（BOM 或 1.7+ 均可），minSdk 24。Android 13 以下没有 AGSL，折射会降级成普通模糊。

## 用法

所有组件都要传同一个 `Backdrop`，而这个 `Backdrop` 必须是**背景那一层**记录的：

```kotlin
val backdrop = rememberLayerBackdrop()

Box(Modifier.fillMaxSize()) {
    // 背景（壁纸/图片/渐变都行）必须打上 layerBackdrop，玻璃才有东西可折射
    Box(
        Modifier
            .fillMaxSize()
            .layerBackdrop(backdrop)
            .background(Brush.linearGradient(listOf(...)))
    )

    // 玻璃控件
    LiquidButton(onClick = {}, backdrop = backdrop) { Text("按钮") }
    LiquidToggle(selected = { on }, onSelect = { on = it }, backdrop = backdrop)
    LiquidSlider(
        value = { v }, onValueChange = { v = it },
        valueRange = 0f..1f, visibilityThreshold = 0.01f,
        backdrop = backdrop
    )
    LiquidGlassCard(backdrop = backdrop) { Text("卡片") }
    LiquidGlassSearchField(backdrop = backdrop, value = q, onValueChange = { q = it })
    LiquidBottomTabs(
        selectedTabIndex = { i }, onTabSelected = { i = it },
        backdrop = backdrop, tabsCount = 3
    ) { /* 3 个 tab 的内容 */ }
}
```

想直接看全部效果：`setContent { GlassGalleryScreen() }`。

## 包名

这批文件统一在 `package dev.ych.glass`。放进自己工程时改第一行 `package` 和相互 import 即可，其余代码不用动。
