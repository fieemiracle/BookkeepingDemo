# 记账首页最小版

## 功能名称

内存版记账首页

## 目标

- 用 `XML + Kotlin` 做出第一个可运行的记账页面
- 支持输入内容和金额
- 点击按钮后在列表里新增一条账单
- 数据先只存在内存里

## 涉及文件

- `app/src/main/res/layout/activity_main.xml`
- `app/src/main/res/layout/item_bill.xml`
- `app/src/main/java/com/example/bookkeepingdemo/MainActivity.kt`
- `app/src/main/java/com/example/bookkeepingdemo/BillItem.kt`
- `app/src/main/java/com/example/bookkeepingdemo/BillAdapter.kt`
- `app/src/main/res/values/strings.xml`
- `app/src/main/res/values/colors.xml`
- `app/build.gradle.kts`
- `gradle/libs.versions.toml`

## 关键实现思路

- 页面整体放在 `activity_main.xml`
- 单条账单样式拆到 `item_bill.xml`
- 用 `RecyclerView` 显示账单列表
- 用 `MutableList<BillItem>` 作为内存数据源
- 点击 `添加` 后，创建新的 `BillItem` 并插入列表头部

## 遇到的问题

- 默认模板没有 `RecyclerView` 依赖，需要手动补上
- 第一版先不做持久化，避免一开始引入过多概念

## 当前结果

- 默认 `Hello World` 页面已替换为记账首页
- 支持新增账单并实时展示
- 空列表时会显示提示文案

## 下一步计划

- 增加总金额展示
- 增加删除账单功能
- 把数据迁移到 `ViewModel`
