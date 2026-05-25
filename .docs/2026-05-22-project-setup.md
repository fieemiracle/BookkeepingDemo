# 项目初始化记录

## 功能名称

项目初始化与开发文档约定

## 目标

- 创建 `BookkeepingDemo` Android 项目
- 确认项目可以完成 Gradle 同步并在模拟器中运行
- 建立 `docs/` 目录，作为后续功能记录位置

## 涉及文件

- `README.md`
- `docs/README.md`
- `docs/2026-05-22-project-setup.md`
- `gradle/wrapper/gradle-wrapper.properties`
- `.gitignore`

## 关键实现思路

- 使用 Android Studio 的 `Empty Views Activity` 模板创建项目
- 保持技术路线为 `XML + Kotlin`
- 将 Gradle Wrapper 地址恢复为官方分发地址，避免提交本机绝对路径
- 用 `docs/` 统一沉淀后续功能文档

## 遇到的问题

- Android Studio 下载 Gradle 超时
- 本地调试时曾临时改为本机 Gradle zip 路径，后续已从仓库和历史中清理

## 当前结果

- 项目已可以在模拟器中运行
- 仓库已初始化并推送到远端
- `docs/` 目录已建立

## 下一步计划

- 开始实现第一个记账页面
- 每次新增功能后，在 `docs/` 下新增对应记录文档
