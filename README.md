

# StudentApp —— 基于 Spring Boot 的登录态与权限示例项目

> 一个用于演示 **JWT 登录态控制 + Redis 辅助能力 + 统一异常处理 + 接口文档** 的后端示例项目
> 目标：**清晰、可运行、可扩展**

---

## 一、项目简介

StudentApp 是一个基于 **Spring Boot 2.7.18** 的后端示例项目，围绕 **登录态设计** 这一核心问题，完整实现了：

* JWT 登录与校验
* Redis 辅助登录态管理
* 同账号登录互踢
* 验证码校验
* 统一异常与统一接口返回
* Swagger / Knife4j 接口文档

项目不追求“功能多”，而是聚焦 **「登录体系如何在真实项目中落地」**，适合作为：

* 学习示例
* 教学项目
* 登录模块模板参考

---

## 二、技术栈说明

| 分类   | 技术                                        |
| ---- | ----------------------------------------- |
| 核心框架 | Spring Boot 2.7.18                        |
| Web  | Spring MVC                                |
| 数据库  | MySQL 8.x                                 |
| ORM  | Spring Data JPA                           |
| 缓存   | Redis（RedisTemplate）                      |
| 登录态  | JWT（io.jsonwebtoken）                      |
| 接口文档 | Springfox Swagger 3.0.0（Knife4j 3.0.3 UI） |
| 构建工具 | Maven                                     |
| JDK  | Java 17（Temurin 17）                       |

---

## 三、项目功能列表

### 1️⃣ 登录与登录态管理

* 登录接口（账号 + 验证码）
* JWT 生成与解析
* Authorization Header 校验
* 登录状态存入 Redis
* **同账号登录互踢（基于 Redis 中 userId → token 映射实现登录态覆盖）**
* 退出登录（清理 Redis 登录态）

---

### 2️⃣ 验证码功能（Redis）

* 验证码生成
* Redis TTL 控制有效期
* 防止验证码重复使用

---

### 3️⃣ 异常与返回结构统一

* 业务异常（400）
* 未登录异常（401）
* 无权限异常（403）
* 全局异常统一返回 `Result` 结构

---

### 4️⃣ 接口文档

* Swagger JSON：`/v2/api-docs`
* Knife4j UI：`/doc.html`
* 接口 Header / Body / 参数完整展示

---

## 四、项目结构说明（核心部分）

```
studentapp
├── config
│   ├── SwaggerConfig.java        # Swagger / Knife4j 配置
│   └── WebConfig.java            # 拦截器注册
│
├── controller
│   ├── AuthController.java       # 登录 / 验证码 / 退出登录
│   └── StudentController.java    # 示例业务接口
│
├── exception
│   ├── BaseBusinessException.java
│   ├── BusinessException.java
│   ├── UnauthorizedException.java
│   └── ForbiddenException.java
│
├── interceptor
│   └── JwtAuthInterceptor.java   # JWT 校验拦截器
│
├── service
│   └── AuthService.java          # 登录、验证码、Redis 登录态管理
│
├── util
│   └── JwtUtil.java              # JWT 工具类
│
└── common
    └── Result.java               # 统一返回结构
```

> Redis 使用 `RedisTemplate`，直接在 `AuthService` 中操作，用于 **登录态管理与验证码校验**。

---

## 五、登录流程说明（重点）

### ① 获取验证码

```
GET /auth/captcha?uuid=xxxx
```

* `uuid`：前端生成的唯一标识
* 验证码存入 Redis，并设置 TTL

---

### ② 登录

```
POST /auth/login
Content-Type: application/json
```

**Body 示例：**

```json
{
  "username": "admin",
  "password": "123456",
  "uuid": "xxxx",
  "captcha": "abcd"
}
```

**登录流程：**

1. 校验参数完整性
2. 校验验证码（Redis）
3. 校验账号密码（示例中为简化逻辑）
4. 生成 JWT
5. Redis 中保存登录态（实现同账号互踢）
6. 返回 token

---

### ③ 携带 Token 访问受保护接口

```
Authorization: Bearer xxxxxx
```

* 由 `JwtAuthInterceptor` 统一校验
* 校验失败抛出对应异常（401 / 403）

---

### ④ 退出登录

```
POST /auth/logout
Authorization: Bearer xxxxxx
```

* 根据 JWT 中的 `userId`
* 清理 Redis 中对应的登录态

---

## 六、接口文档访问方式

> 默认端口：**8093**

| 类型           | 地址                                                                     |
| ------------ | ---------------------------------------------------------------------- |
| Swagger JSON | [http://localhost:8093/v2/api-docs](http://localhost:8093/v2/api-docs) |
| Knife4j UI   | [http://localhost:8093/doc.html](http://localhost:8093/doc.html)       |

---

## 七、项目启动步骤

### 1️⃣ 环境准备

* JDK：17
* MySQL：已创建数据库
* Redis：已启动（默认 6379）

---

### 2️⃣ 修改配置

编辑 `application.yml`，确认以下配置正确：

* 数据库连接信息
* Redis 连接信息
* JWT secret 与过期时间

---

### 3️⃣ 启动项目

```bash
mvn spring-boot:run
```

或直接运行 `StudentAppApplication.java`

---

## 八、项目定位说明（重要）

这是一个 **教学 / 示例 / 登录体系模板项目**，而不是完整业务系统：

* 不包含复杂权限模型
* 不包含完整用户体系
* 不追求功能数量

但它**真实解决了**：

* 登录态如何设计
* JWT 如何落地
* Redis 在登录体系中的实际作用

---

## 九、后续可扩展方向（非当前目标）

* RBAC 权限模型
* 刷新 Token 机制
* 分布式登录态
* Spring Security 接入

---

## 十、作者说明

该项目用于 **个人学习、教学与示例展示**，强调：

* 工程结构清晰
* 设计思路可读
* 能运行、可复现

