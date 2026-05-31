# 研途 | StudyAssistant

面向考研、考公的 Android 学习助手

一款专为备考考生打造的一站式学习工具，集成番茄专注钟、单词背诵、考点速记、错题记录、资料管理、富文本笔记、PDF 标注、桌面小组件等功能，帮助科学规划时间、高效备考。

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=flat&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=flat&logo=jetpackcompose&logoColor=white)
![Material 3](https://img.shields.io/badge/Material%203-757575?style=flat&logo=materialdesign&logoColor=white)
![Room](https://img.shields.io/badge/Room-3DDC84?style=flat&logo=android&logoColor=white)
![Hilt](https://img.shields.io/badge/Hilt-FF6F00?style=flat&logo=google&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-blue.svg)

---

## 功能特性

### 考试倒计时与打卡

![image-20260601010422937](assets/image-20260601010422937.png)

- 自定义考试日期，首页展示倒计时天数
- 每日打卡，记录连续打卡天数与累计备考天数
- 支持考研、考公、自定义考试模式，数据独立管理

### 番茄专注钟

![image-20260601010402088](assets/image-20260601010402088.png)

- 专注/休息循环计时，支持自定义时长与循环次数
- 内置白噪音（雨声、海浪、咖啡厅、图书馆、篝火等 8 种）
- 前台服务保证计时不受后台影响

### 单词背诵
- 内置考研/考公词库
- 标记认识、模糊、不认识，智能安排复习
- 记录每日背词量与累计背词量

### 考点速记
- 按科目整理核心考点
- 支持新增、删除、翻阅

### 错题记录
- 记录易错题目与答案
- 考前集中复习，查漏补缺

### 待办事项
- 学习任务管理，支持优先级排序
- 任务完成率统计，一目了然

### 资料管理
- 文件夹分类管理学习资料
- 导入 PDF、图片、文档等文件
- 富文本笔记编辑，支持加粗、斜体、标题、居中、颜色、字号等格式
- PDF 标注与手写批注

### 备忘录
- 快速记录学习灵感与计划
- 支持置顶功能

### 桌面小组件
- 长按桌面添加小组件
- 显示考试倒计时、今日任务、番茄钟统计

---

## 技术栈

| 技术 | 说明 |
|------|------|
| Kotlin | 开发语言 |
| Jetpack Compose | 声明式 UI 框架 |
| Material 3 | Material Design 设计规范 |
| Room | 本地数据库 |
| Hilt | 依赖注入 |
| Navigation Compose | 页面导航 |
| Glance | 桌面小组件 |
| Coroutines + Flow | 异步与响应式编程 |
| MVVM | 架构模式 |

## 项目结构

```
app/src/main/java/com/example/studyassistant/
├── data/
│   ├── local/
│   │   ├── dao/          # Room DAO 接口
│   │   ├── database/     # Room 数据库定义
│   │   └── entity/       # 数据实体
│   └── repository/       # 数据仓库层
├── di/                   # Hilt 依赖注入模块
├── service/              # 前台服务（番茄钟计时、白噪音播放）
├── ui/
│   ├── exam/             # 考点速记
│   ├── home/             # 首页
│   ├── navigation/       # 导航路由
│   ├── plan/             # 待办事项、备忘录、错题本
│   ├── pomodoro/         # 番茄钟
│   ├── profile/          # 个人中心
│   ├── resource/         # 资料管理、富文本编辑、PDF 标注
│   ├── settings/         # 设置页面
│   ├── theme/            # 主题配色
│   └── word/             # 单词背诵
└── widget/               # 桌面小组件
```

## 构建与运行

**环境要求：**
- Android Studio Hedgehog 或更高版本
- JDK 17
- Android SDK 34
- 最低支持 Android 8.0 (API 26)

**构建命令：**

```bash
# 调试版
./gradlew assembleDebug

# 发布版
./gradlew assembleRelease
```

生成的 APK 位于 `app/build/outputs/apk/` 目录下。

## 开源协议

本项目仅供学习交流使用。
