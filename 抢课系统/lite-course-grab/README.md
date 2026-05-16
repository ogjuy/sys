# 抢课系统 - VSCode 运行指南

## 项目简介
这是一个基于 Spring Boot 的抢课系统，使用 H2 数据库，支持防超卖和防重复抢课功能。

## 环境要求
- Java 21+
- Maven 3.9+ (已配置在 D:\apache-maven-3.9.15)
- VSCode

## 在 VSCode 中运行

### 第一步：安装推荐扩展
1. 打开 VSCode
2. 按 `Ctrl+Shift+X` 打开扩展面板
3. 搜索并安装以下扩展：
   - Java Extension Pack (vscjava.vscode-java-pack)
   - Spring Boot Extension Pack (pivotal.vscode-boot-dev-pack)
   - Spring Boot Dashboard (vscjava.vscode-spring-boot-dashboard)

### 第二步：打开项目
1. 在 VSCode 中选择 `文件` -> `打开文件夹`
2. 选择 `c:\Users\a1875\Desktop\抢课系统\lite-course-grab` 文件夹

### 第三步：运行项目

#### 方式一：使用 Spring Boot Dashboard（推荐）
1. 在 VSCode 左侧找到 "Spring Boot Dashboard"
2. 展开项目，点击播放按钮启动

#### 方式二：使用调试模式
1. 按 `F5` 或点击左侧调试图标
2. 选择 "Launch Application" 配置
3. 点击绿色播放按钮

#### 方式三：使用任务
1. 按 `Ctrl+Shift+P` 打开命令面板
2. 输入 "Tasks: Run Task"
3. 选择 "Maven: Spring Boot Run"

### 第四步：访问应用
- 启动成功后，浏览器会自动打开或手动访问：`http://localhost:8080`
- 即可看到抢课系统的界面

## 功能使用

### 1. 初始化课程
- 首次访问时，系统会自动初始化 3 门课程
- 也可以手动访问：`http://localhost:8080/init`

### 2. 抢课操作
1. 在页面输入框中输入用户 ID（如：user1）
2. 点击课程对应的 "抢课" 按钮
3. 系统会显示抢课结果

### 3. 查看课程列表
- 访问：`http://localhost:8080/courses`
- 可以查看所有课程的详细信息

### 4. H2 数据库控制台
- 访问：`http://localhost:8080/h2-console`
- 用户名：`sa`，密码留空
- JDBC URL：`jdbc:h2:file:./data/course`

## 项目结构

```
lite-course-grab/
├── .vscode/
│   ├── launch.json       # 调试配置
│   ├── tasks.json        # 任务配置
│   └── extensions.json   # 推荐扩展
├── src/
│   └── main/
│       ├── java/com/example/
│       │   ├── Application.java       # 启动类
│       │   ├── entity/                # 实体类
│       │   ├── repository/            # 数据访问
│       │   ├── service/               # 业务逻辑
│       │   ├── controller/            # 控制器
│       │   └── config/                # 配置
│       └── resources/
│           ├── static/
│           │   └── index.html         # 前端页面
│           └── application.yml        # 应用配置
├── data/                               # 数据库文件
├── pom.xml                             # Maven 配置
├── start.bat                           # Windows 启动脚本
└── README.md                           # 本文件
```

## 技术栈

- **后端**：Spring Boot 3.2, Spring Data JPA
- **数据库**：H2
- **前端**：原生 HTML/CSS/JavaScript
- **构建工具**：Maven

## 注意事项

1. 确保 Maven 路径正确（当前配置为 D:\apache-maven-3.9.15）
2. 确保 Java 版本为 21 或更高
3. 首次运行需要下载依赖，可能需要一些时间
4. 数据库文件会自动保存在 data 目录下

## 常见问题

### 问题：找不到 Maven 命令
解决：确保 Maven 正确安装，并检查 tasks.json 中的 Maven 路径

### 问题：Java 版本不匹配
解决：修改 launch.json 中的 JAVA_HOME 路径

### 问题：端口 8080 被占用
解决：修改 application.yml 中的端口配置
