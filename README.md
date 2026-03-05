# 鸡饲料 - Android应用

一个现代化的菜品管理应用，支持添加菜品、编辑菜品信息和随机抽取菜品功能。

## 功能特性

- 添加菜品：支持菜名、照片、菜谱三个属性
- 编辑菜品：所有属性均可编辑
- 照片上传：支持从相册选择照片
- 随机抽取：一键从所有菜品中随机选择一道菜

## 技术栈

- Kotlin
- Jetpack Compose (Material 3)
- Room Database
- MVVM Architecture
- Coil (图片加载)

## 构建APK步骤

### 前置要求

1. 安装 [Android Studio](https://developer.android.com/studio) (最新版本)
2. 安装 JDK 17 或更高版本

### 构建步骤

1. 打开 Android Studio
2. 选择 "Open an Existing Project"
3. 选择本项目文件夹
4. 等待 Gradle 同步完成
5. 点击菜单 Build -> Build Bundle(s) / APK(s) -> Build APK(s)
6. APK 文件将生成在 `app/build/outputs/apk/debug/app-debug.apk`

### 安装到手机

1. 将 APK 文件传输到 Android 手机
2. 在手机上打开 APK 文件
3. 允许安装来自未知来源的应用
4. 完成安装

## 项目结构

```
app/src/main/java/com/chickenfeed/app/
├── MainActivity.kt           # 主Activity
├── data/
│   ├── model/Dish.kt        # 数据模型
│   ├── dao/DishDao.kt       # 数据访问对象
│   ├── database/AppDatabase.kt # 数据库
│   └── repository/DishRepository.kt # 数据仓库
└── ui/
    ├── theme/               # 主题配置
    ├── screens/             # 界面组件
    └── viewmodel/           # 视图模型
```

## 系统要求

- Android 15 (API 35) 或更高版本
