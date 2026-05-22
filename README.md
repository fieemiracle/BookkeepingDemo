# BookkeepingDemo

一个用于学习 Android `XML + Kotlin` 开发方式的记账 Demo 项目。

当前项目由 Android Studio 使用 `Empty Views Activity` 模板创建，后续会基于它逐步实现一个简单的记账页面。

## 当前技术栈

- Kotlin
- Android Views / XML Layout
- Gradle Kotlin DSL
- minSdk 24

## 项目结构

```text
BookkeepingDemo/
├── app/
│   ├── src/main/java/com/example/bookkeepingdemo/MainActivity.kt
│   ├── src/main/res/layout/activity_main.xml
│   └── src/main/AndroidManifest.xml
├── gradle/
├── build.gradle.kts
└── settings.gradle.kts
```

## 本次搭建过程记录

这次项目是按传统 Android View 项目方式创建的，适合拿来练习和理解大型 `XML + Kotlin` 项目。

### 1. 创建项目

在 Android Studio 中选择：

- Template: `Empty Views Activity`
- Name: `BookkeepingDemo`
- Language: `Kotlin`
- Minimum SDK: `API 24`
- Build configuration language: `Kotlin DSL`

说明：

- 这里选 `Views Activity`，不是 `Compose`
- 这样生成的结构更接近传统 Android 业务项目，也更适合学习 XML 页面和 Kotlin 逻辑之间的关系

### 2. 解决 Gradle 下载超时

创建项目时，Android Studio 下载 Gradle 失败，报错为连接超时。

已采用本地 Gradle zip 的方式解决：

1. 手动下载 `gradle-9.4.1-bin.zip`
2. 修改 `gradle/wrapper/gradle-wrapper.properties`
3. 将 `distributionUrl` 临时改为本地文件地址

```properties
distributionUrl=file\:///absolute/path/to/gradle-9.4.1-bin.zip
```

注意：

- 这是本机临时做法，不应提交到版本库
- 提交前需要改回官方地址

### 3. Gradle 同步

在 Android Studio 中执行：

```text
File -> Sync Project with Gradle Files
```

同步成功后，项目即可正常构建。

### 4. 首次运行

执行流程：

1. 在 `Device Manager` 中创建模拟器
2. 选择运行配置 `app`
3. 点击右上角 `Run`

结果：

- 默认模板页面成功运行
- 模拟器可以正常启动
- 当前 `MainActivity` 与 `activity_main.xml` 已联通

## 运行项目

### Android Studio

1. 打开项目
2. 等待 Gradle Sync 完成
3. 选择模拟器或真机
4. 运行 `app`

### 命令行

```bash
./gradlew assembleDebug
./gradlew installDebug
```

## 当前代码入口

- Activity 入口：[app/src/main/java/com/example/bookkeepingdemo/MainActivity.kt](app/src/main/java/com/example/bookkeepingdemo/MainActivity.kt)
- 页面布局：[app/src/main/res/layout/activity_main.xml](app/src/main/res/layout/activity_main.xml)
- 应用清单：[app/src/main/AndroidManifest.xml](app/src/main/AndroidManifest.xml)

## 下一步计划

后续会基于这个空模板逐步实现一个简单的记账页面，包括：

1. 标题区域
2. 输入内容和金额
3. 添加按钮
4. 账单列表
5. RecyclerView + Adapter
