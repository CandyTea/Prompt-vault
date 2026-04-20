# Prompt Vault

一个基于 `Spring Boot + 原生 HTML/CSS/JavaScript` 的前后端一体化项目，用于整理、分类、检索、收藏和复用 AI Prompt。

该项目适合用作：

- 大学毕业设计 / 课程设计
- Spring Boot 全栈练习项目
- AI Prompt 管理小型实用系统

## 项目特色

- Prompt 新增、查看、编辑、删除
- 按关键词搜索
- 按分类筛选
- 收藏常用 Prompt
- 统计面板展示总量、收藏数、启用数、累计使用次数
- 预置示例数据，开箱即用
- H2 内存数据库，部署简单，便于答辩展示
- Spring Boot 直接托管前端页面与接口

## 技术栈

### 后端

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

### 前端

- HTML5
- CSS3
- JavaScript

## 项目结构

```text
Web_Springboot_Test1/
├─ src/main/java/com/promptvault/
│  ├─ config/        # 配置、跨域、示例数据初始化
│  ├─ controller/    # REST 接口
│  ├─ dto/           # 请求与统计对象
│  ├─ model/         # 实体与枚举
│  ├─ repository/    # 数据访问层
│  └─ service/       # 业务层
├─ src/main/resources/
│  ├─ application.yml
│  └─ static/
│     ├─ index.html
│     ├─ app.js
│     └─ styles.css
├─ frontend/         # 旧版独立前端目录（历史遗留，不作为当前运行入口）
├─ pom.xml
└─ README.md
```

> 当前实际生效的后端代码包为 `com.promptvault`。

---

## 环境要求

- JDK 17
- Maven 3.8+

建议先检查版本：

```bash
java -version
mvn -v
```

如果你电脑里装了多个 Java 版本，请确保 Maven 实际使用的是 **Java 17**。

---

## 项目启动教程

### 1. 进入项目目录

```bash
cd "E:\Cursor Project\Web_Springboot_Test1"
```

### 2. 启动项目

推荐直接执行：

```bash
mvn spring-boot:run
```

如果本机安装了多个 Java，建议先显式指定 JDK 17，再启动：

```powershell
$env:JAVA_HOME="C:\Program Files\Java\jdk-17.0.7"
$env:Path="$env:JAVA_HOME\bin;$env:Path"
mvn -f "E:\Cursor Project\Web_Springboot_Test1\pom.xml" org.springframework.boot:spring-boot-maven-plugin:3.3.5:run -DskipTests
```

### 3. 启动成功标志

日志中出现类似信息，说明后端已启动成功：

```text
Tomcat started on port 8080
Started PromptVaultApplication
```

### 4. 打开系统

启动成功后访问：

- 首页：`http://localhost:8080/`
- Prompt 接口：`http://localhost:8080/api/prompts`
- 健康检查：`http://localhost:8080/api/prompts/health`
- H2 控制台：`http://localhost:8080/h2-console`

### 5. 停止项目

在终端中按：

```text
Ctrl + C
```

---

## 常见启动问题

### 1. `class file version 61.0`

含义：当前 Maven 使用的不是 JDK 17，而是更低版本 Java。

解决方法：

- 执行 `mvn -v`
- 确认其中的 `Java version` 为 `17`
- 如果不是，则切换 `JAVA_HOME` 到 JDK 17 后重新启动

### 2. `Port 8080 was already in use`

含义：8080 端口被其他进程占用。

解决方法：

- 关闭占用 8080 的程序
- 或者改端口启动，例如：

```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"
```

然后访问：`http://localhost:8081`

### 3. 控制台中文乱码

Windows PowerShell 下可先执行：

```powershell
chcp 65001
```

项目内也已补充 UTF-8 配置，但若终端本身是 GBK，控制台仍可能显示乱码。

---

## 页面使用教程

系统首页就是主要管理入口：

- 首页地址：`http://localhost:8080/`

### 1. 查看 Prompt 列表

打开首页后，左侧会显示 Prompt 列表，点击任意一条即可在右侧查看详情。

详情区可查看：

- 标题
- 分类
- 使用场景
- 状态
- 难度
- 推荐模型
- 来源
- 使用次数
- 标签
- Prompt 正文
- 备注

### 2. 新增 Prompt

点击页面右上角的：

- `+ 新建 Prompt`

然后在弹窗中填写信息：

- 标题
- 分类
- 使用场景
- 推荐模型
- 难度
- 状态
- 来源
- 使用次数
- 摘要
- 标签（英文逗号分隔）
- Prompt 内容
- 备注
- 是否收藏

填写完成后点击：

- `保存`

系统会调用后端接口创建一条新的 Prompt。

### 3. 编辑 Prompt

在右侧详情区点击：

- `编辑`

修改内容后点击 `保存` 即可更新。

### 4. 删除 Prompt

在右侧详情区点击：

- `删除`

确认后即可删除该 Prompt。

### 5. 收藏 Prompt

在右侧详情区点击：

- `加入收藏`
- 或 `取消收藏`

即可切换收藏状态。

### 6. 使用次数 +1

在右侧详情区点击：

- `+1 使用次数`

即可为该 Prompt 的使用次数加一。

### 7. 搜索与筛选

页面顶部支持：

- 关键词搜索
- 分类筛选
- 仅看收藏

关键词会匹配标题、内容、场景、标签等信息。

---

## 后台管理方式

本项目目前没有单独拆分“管理员后台页面”，当前的首页本身就具备基础后台管理能力。

你可以通过以下 3 种方式管理数据：

### 方式一：通过前台页面管理

入口：`http://localhost:8080/`

适合：

- 日常使用
- 答辩演示
- 手动维护 Prompt 数据

支持：

- 新增
- 查看
- 编辑
- 删除
- 收藏
- 统计
- 筛选

### 方式二：通过 REST API 管理

入口：`http://localhost:8080/api/prompts`

适合：

- Postman / Apifox 联调
- 前后端分离开发
- 脚本自动导入数据

### 方式三：通过 H2 控制台管理

入口：`http://localhost:8080/h2-console`

H2 连接信息：

- JDBC URL：`jdbc:h2:mem:promptvault`
- User Name：`sa`
- Password：留空

适合：

- 直接查看数据表
- 执行 SQL
- 演示数据库结构

示例 SQL：

```sql
SHOW TABLES;
SELECT * FROM PROMPTS;
SELECT * FROM PROMPT_TAGS;
```

> 注意：当前使用的是 H2 内存数据库，应用停止后数据会丢失。

---

## API 文档

接口统一前缀：

```text
/api/prompts
```

### 1. 健康检查

**请求方式**

```http
GET /api/prompts/health
```

**响应示例**

```json
{
  "status": "ok",
  "message": "Prompt Vault API 运行正常"
}
```

---

### 2. 查询全部 Prompt

**请求方式**

```http
GET /api/prompts
```

**可选查询参数**

- `keyword`：关键词搜索
- `category`：按分类筛选
- `favorite`：是否仅查询收藏，值为 `true` 或 `false`

**请求示例**

```http
GET /api/prompts?keyword=论文&category=学术写作&favorite=true
```

---

### 3. 查询单个 Prompt

**请求方式**

```http
GET /api/prompts/{id}
```

**请求示例**

```http
GET /api/prompts/1
```

---

### 4. 新增 Prompt

**请求方式**

```http
POST /api/prompts
Content-Type: application/json
```

**请求体字段说明**

- `title`：标题，必填，最多 120 字符
- `category`：分类，必填，最多 80 字符
- `scenario`：使用场景，必填，最多 80 字符
- `summary`：摘要，必填，最多 300 字符
- `content`：Prompt 内容，必填
- `modelSuggestion`：推荐模型，可选，最多 120 字符
- `difficulty`：难度，必填，可选值：`BEGINNER`、`INTERMEDIATE`、`ADVANCED`
- `status`：状态，必填，可选值：`ACTIVE`、`DRAFT`、`ARCHIVED`
- `favorite`：是否收藏，可选，布尔值
- `useCount`：使用次数，可选，整数
- `source`：来源，可选，最多 120 字符
- `notes`：备注，可选，最多 400 字符
- `tags`：标签数组，可选

**请求体示例**

```json
{
  "title": "论文提纲生成器",
  "category": "学术写作",
  "scenario": "毕业设计",
  "summary": "根据论文主题快速生成论文提纲。",
  "content": "请根据以下论文题目生成完整提纲：{{topic}}",
  "modelSuggestion": "GPT-4o",
  "difficulty": "BEGINNER",
  "status": "ACTIVE",
  "favorite": true,
  "useCount": 0,
  "source": "手动录入",
  "notes": "适合论文初稿准备阶段",
  "tags": ["论文", "提纲", "毕业设计"]
}
```

**成功响应**

- 状态码：`201 Created`

---

### 5. 更新 Prompt

**请求方式**

```http
PUT /api/prompts/{id}
Content-Type: application/json
```

**说明**

- 更新时通常提交完整对象
- 请求体结构与新增接口一致

**请求示例**

```http
PUT /api/prompts/1
```

```json
{
  "title": "论文提纲生成器（更新版）",
  "category": "学术写作",
  "scenario": "毕业设计",
  "summary": "根据论文主题快速生成更完整的论文提纲。",
  "content": "请根据以下论文题目生成详细提纲，并补充章节说明：{{topic}}",
  "modelSuggestion": "GPT-4o",
  "difficulty": "INTERMEDIATE",
  "status": "ACTIVE",
  "favorite": true,
  "useCount": 3,
  "source": "手动录入",
  "notes": "更新了输出要求",
  "tags": ["论文", "提纲", "毕业设计", "更新"]
}
```

---

### 6. 删除 Prompt

**请求方式**

```http
DELETE /api/prompts/{id}
```

**请求示例**

```http
DELETE /api/prompts/1
```

**成功响应**

- 状态码：`204 No Content`

---

### 7. 切换收藏状态

**请求方式**

```http
PATCH /api/prompts/{id}/favorite
```

**请求示例**

```http
PATCH /api/prompts/1/favorite
```

**说明**

- 每调用一次，当前 Prompt 的收藏状态会自动切换

---

### 8. 使用次数加一

**请求方式**

```http
PATCH /api/prompts/{id}/use
```

**请求示例**

```http
PATCH /api/prompts/1/use
```

**说明**

- 每调用一次，当前 Prompt 的 `useCount` 增加 1

---

### 9. 获取统计信息

**请求方式**

```http
GET /api/prompts/dashboard/stats
```

**响应说明**

返回统计面板所需信息，包括：

- Prompt 总数
- 收藏数量
- 启用状态数量
- 累计使用次数

---

### 10. 获取分类列表

**请求方式**

```http
GET /api/prompts/meta/categories
```

**响应示例**

```json
[
  "学术写作",
  "市场营销",
  "办公提效",
  "内容创作"
]
```

---

## 错误响应说明

### 1. 参数校验失败

状态码：`400 Bad Request`

```json
{
  "message": "请求参数校验失败",
  "errors": {
    "title": "标题不能为空",
    "category": "分类不能为空"
  }
}
```

### 2. 资源不存在

状态码：`404 Not Found`

```json
{
  "message": "未找到对应数据"
}
```

### 3. 服务器内部错误

状态码：`500 Internal Server Error`

```json
{
  "message": "服务器内部错误，请稍后重试"
}
```

---

## PowerShell 调用 API 示例

### 新增 Prompt

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/prompts" `
  -Method Post `
  -ContentType "application/json; charset=utf-8" `
  -Body '{
    "title":"英语作文润色助手",
    "category":"语言学习",
    "scenario":"英语写作",
    "summary":"帮助润色英文作文表达",
    "content":"请帮我润色下面这段英文作文，并指出语法错误：{{text}}",
    "modelSuggestion":"GPT-4o",
    "difficulty":"BEGINNER",
    "status":"ACTIVE",
    "favorite":false,
    "useCount":0,
    "source":"手动录入",
    "notes":"适合四六级作文修改",
    "tags":["英语","写作","润色"]
  }'
```

### 查询全部 Prompt

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/prompts" -Method Get
```

### 删除指定 Prompt

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/prompts/1" -Method Delete
```

---

## 演示建议

如果你要用于毕业设计答辩，推荐按下面顺序演示：

1. 启动项目并展示首页
2. 展示系统统计卡片
3. 新增一条 Prompt
4. 搜索并筛选 Prompt
5. 收藏某条 Prompt
6. 演示编辑、删除功能
7. 打开 H2 控制台展示数据库表
8. 打开 `/api/prompts/health` 和 `/api/prompts` 展示后端接口

---

## 后续可扩展方向

- 接入 MySQL 持久化存储
- 增加用户登录与权限管理
- 支持 Prompt 一键复制
- 增加标签云与图表分析
- 对接 AI 接口直接运行 Prompt
- 增加真正独立的后台管理系统页面

---

## 作者说明

这是一个面向学习、展示和课程答辩场景的示例项目，结构清晰，便于二次开发、功能扩展和论文撰写。
