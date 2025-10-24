# 翻译应用

一个基于Spring Boot的翻译应用，可以输入中文词条并获取翻译结果。

## 功能特性

- 🌐 输入中文词条进行翻译
- 📝 查看所有翻译历史记录
- 💾 数据持久化存储
- 🎨 现代化响应式UI设计
- ⚡ 实时数据更新

## 技术栈

### 后端
- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 内存数据库
- Maven

### 前端
- HTML5
- CSS3 (响应式设计)
- JavaScript (ES6+)
- Fetch API

## 项目结构

```
translation-app/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/translation/
│       │       ├── TranslationApplication.java
│       │       ├── controller/
│       │       │   └── TranslationController.java
│       │       ├── entity/
│       │       │   └── Translation.java
│       │       ├── repository/
│       │       │   └── TranslationRepository.java
│       │       └── service/
│       │           └── TranslationService.java
│       └── resources/
│           ├── application.yml
│           └── static/
│               └── index.html
├── pom.xml
└── README.md
```

## 运行说明

### 前提条件
- Java 17 或更高版本
- Maven 3.6 或更高版本

### 运行步骤

1. **克隆或下载项目**
   ```bash
   cd translation-app
   ```

2. **编译项目**
   ```bash
   mvn clean compile
   ```

3. **运行应用**
   ```bash
   mvn spring-boot:run
   ```

4. **访问应用**
   - 主页面: http://localhost:8080
   - H2数据库控制台: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:testdb`
     - 用户名: `sa`
     - 密码: `password`

## API接口

### 提交翻译
- **URL**: `POST /api/translations`
- **请求体**:
  ```json
  {
    "chineseText": "你好世界"
  }
  ```
- **响应**:
  ```json
  {
    "id": 1,
    "chineseText": "你好世界",
    "translatedText": "Translation of: 你好世界",
    "createdAt": "2024-01-01T12:00:00"
  }
  ```

### 获取所有翻译
- **URL**: `GET /api/translations`
- **响应**:
  ```json
  [
    {
      "id": 1,
      "chineseText": "你好世界",
      "translatedText": "Translation of: 你好世界",
      "createdAt": "2024-01-01T12:00:00"
    }
  ]
  ```

## 使用说明

1. 打开浏览器访问 http://localhost:8080
2. 在输入框中输入要翻译的中文词条
3. 点击"提交翻译"按钮
4. 点击"获取全部翻译"按钮查看所有翻译记录

## 开发说明

### 数据库
- 使用H2内存数据库，应用重启后数据会清空
- 如需持久化存储，可修改`application.yml`中的数据库配置

### 翻译服务
- 当前使用模拟翻译，返回"Translation of: [原文]"
- 可集成真实的翻译API（如百度翻译、谷歌翻译等）

### 扩展功能
- 支持多语言翻译
- 添加翻译历史搜索
- 实现翻译结果编辑
- 添加用户认证

## 故障排除

### 常见问题

1. **端口被占用**
   - 修改`application.yml`中的`server.port`配置

2. **Java版本不兼容**
   - 确保使用Java 17或更高版本

3. **Maven依赖下载失败**
   - 检查网络连接
   - 尝试使用国内Maven镜像

## 许可证

MIT License
