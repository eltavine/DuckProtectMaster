# DuckProtectMaster

DuckProtectMaster 是一个面向 Java 字节码的程序保护工具，用于在应用发布前增加逆向分析难度。工具支持对 JAR、class 文件和目录中的类进行处理，并提供图形界面和脚本两种使用方式；所有处理均在本地离线完成。

## 主要功能

- **命名保护**：重命名类、字段、方法及包，支持按规则保留入口点、公共 API 和需要反射访问的成员。
- **字符串与常量保护**：加密字符串常量，改写常量池和数值常量。
- **控制流保护**：变换方法流程、分支与异常处理结构，打乱反编译后的代码结构。
- **引用与反射处理**：重写类与成员引用，适配反射访问，维护资源名与类名映射。
- **结构整理**：裁剪未使用成员，整理类层次与包结构，清理调试信息。
- **辅助工具**：配置文件解析、ProGuard 配置转换、Ant 任务集成、图形界面和堆栈跟踪转换。
- **自动化**：通过脚本模式重复执行保护流程，适合接入构建流水线。

## 环境要求

- JDK 8 或更高版本
- 项目自带 Gradle Wrapper，无需单独安装 Gradle

## 构建

```bash
./gradlew jar
```

输出文件：`build/libs/DuckProtectMaster.jar`

## 运行

图形界面模式：

```bash
./gradlew run
```

或者直接运行构建产物：

```bash
java -jar build/libs/DuckProtectMaster.jar
```

脚本模式：

```bash
java -jar build/libs/DuckProtectMaster.jar <script-file>
```

## Android Java / Kotlin

Android 插件使用独立的 Gradle 构建。原有 `./gradlew jar`、GUI 和脚本入口不需要安装 Android SDK。Android 路径要求 JDK 17 或更高版本、数字形式的 `compileSdk` 和 `minSdk >= 21`。示例使用 Gradle 8.14.5、JDK 21、Android SDK 35 和 Kotlin 2.2.10，验证过 AGP 8.10.1 与 8.13.2。

在 Android 工程的 `settings.gradle` 中将下面的 `includeBuild` 合并到已有的 `pluginManagement`，相对路径按两个工程的实际位置调整。保留完整的 DuckProtectMaster 仓库，插件会通过组合构建打包当前 JVM 引擎。

```groovy
pluginManagement {
    includeBuild('../DuckProtectMaster/android-plugin')
    repositories { google(); mavenCentral(); gradlePluginPortal() }
}
```

在需要保护的应用或库模块的 `build.gradle` 中应用插件。下列配置展示默认值以及一个可选的排除示例。

```groovy
plugins {
    id 'com.android.application' // 库模块使用 com.android.library
    id 'com.eltavine.duckprotect.android'
}

duckProtect {
    enabled = true
    buildTypes = ['release']
    strings = true
    numbers = false
    flow = false
    excludes = ['com.example.bridge.*', 'com.example.Entry']
}
```

- `strings` 使用普通字符串变换，`numbers` 同时处理 int 和 long，`flow` 使用轻量控制流变换。关闭全部三项或设置 `enabled = false` 会跳过插件任务。`excludes` 默认空集，支持完整类名（含其内部类）和以 `.*` 结尾的包前缀（含子包）。
- 每个 variant 单独启动 JVM，在 D8/R8 之前处理当前模块的 `Scope.PROJECT` class。Android 启动类路径、编译依赖与跳过的类只参与类型解析。缺少必要类型、类丢失、签名或 `kotlin.Metadata` 校验失败时，构建会报错。可在模块的 `build/intermediates/duckprotect/<variant>/classes.txt` 查看处理范围和跳过原因。
- Android 路径不执行裁剪、改名、参数签名改写、引用混淆和自动反射改写。R8 的启用和应用 keep 规则沿用工程配置。发布时保留对应的 R8 `mapping.txt`。插件会为新增静态辅助方法生成规则，库模块通过 AGP 将规则传给消费方。最终 R8 仍可优化调用方或裁剪整个未使用的类。
- Android 路径保留原编译器引导调用，禁止额外生成 `invokedynamic`、`MethodHandles` 查找及 `Thread.threadId()`。默认按整类跳过协程状态机、含挂起函数或 Compose 调用约定的类、接口、枚举、记录、资源类和可识别的 Room、Dagger、Hilt、Moshi、序列化生成类。生成类识别依赖名称、父类及方法特征，其他生成器可使用 `excludes`。混淆无法保护必须保密的凭据。

### 构建与回归

在仓库根目录执行以下命令。示例编译混合 Java/Kotlin 应用和一个 Android 库，应用在 Debug 与 Release 都开启三项变换。示例 Release 使用调试签名，仅供本地验证。

```bash
./gradlew -p android-plugin build
./gradlew -p android-sample :app:assembleDebug :app:assembleRelease :app:bundleRelease :model:assembleRelease --configuration-cache
python3 android-sample/verify.py
```

示例构建可加 `-PagpVersion=8.13.2` 切换 AGP，或分别加 `-Pbaseline` 和 `-PstringsOnly` 构建原始基线与仅字符串模式。`verify.py` 用于完整变换构建，检查示例 APK 与 AAB 的主 DEX、应用 mapping、类处理报告与 AAR 规则。基线构建后需重新执行完整变换构建再验证。

设备测试会在指定的测试设备上覆盖安装 `dev.duck.sample`。将 `SERIAL` 换成 `adb devices` 的设备编号，按设备版本选择 `--api 21`、`26` 或 `34`。省略 `--bundletool` 可仅测 APK。每次启动都会核对本次运行标记、跨模块调用、协程、Compose 副作用和序列化往返结果。

```bash
python3 android-sample/verify.py --api 21 --serial SERIAL --bundletool /path/to/bundletool-all.jar
```

## IntelliJ IDEA

1. 打开项目目录，等待 Gradle 同步完成。
2. 将项目 SDK 设置为 JDK 8 或更高版本。
3. 选择 `.idea/runConfigurations/` 中的 **start** 运行配置并启动。

## 目录结构

- `src/main/java`：核心实现
- `src/main/resources`：界面与模板资源
- `demo`：示例归档
- `lib`：本地依赖
