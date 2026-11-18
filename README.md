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

## IntelliJ IDEA

1. 打开项目目录，等待 Gradle 同步完成。
2. 将项目 SDK 设置为 JDK 8 或更高版本。
3. 选择 `.idea/runConfigurations/` 中的 **start** 运行配置并启动。

## 目录结构

- `src/main/java`：核心实现
- `src/main/resources`：界面与模板资源
- `demo`：示例归档
- `lib`：本地依赖
