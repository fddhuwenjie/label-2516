# 宠物领养系统

## How to Run

### Docker 启动（推荐）

```bash
# 启动所有服务
docker-compose up --build -d

# 查看日志
docker-compose logs -f

# 停止服务
docker-compose down
```

访问地址：http://localhost:8081

### 本地启动

**环境要求：**
- JDK 1.8+
- Maven 3.6+
- MySQL 5.7+
- Tomcat 8.5+

**步骤：**

1. 创建数据库：
```sql
CREATE DATABASE pet_adoption DEFAULT CHARACTER SET utf8mb4;
```

2. 导入数据库：
```bash
mysql -u root -p pet_adoption < backend/src/main/resources/init.sql
```

3. 修改数据库连接配置 `backend/src/main/resources/db.properties`

4. 编译部署后端：
```bash
cd backend
mvn clean package
# 将 target/pet-adoption.war 部署到 Tomcat webapps 目录
```

5. 前端文件使用任意 Web 服务器托管（nginx、apache 等）
cd frontend
python -m http.server 8081


## Services

| 服务 | 端口 | 说明 |
|------|------|------|
| Frontend | 8081 | Nginx 静态资源服务 |
| Backend | 8080 (内部) | Tomcat + SSM 应用 |
| MySQL | 3516 | 数据库服务 |

## 测试账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 管理员 | admin | admin123 |
| 普通用户 | user1 | 123456 |
| 普通用户 | user2 | 123456 |

## 题目内容

JavaWeb 宠物领养系统制作思路（从登录切入，全流程落地） 
核心技术栈建议：后端 SSM 框架 + MySQL 数据库，前端 HTML/CSS/JS（可选 Vue 简化交互），服务器用 Tomcat，遵循 MVC 架构分层开发，优先实现核心流程再补优化功能。 
一、前期准备（基础铺垫，避免开发踩坑） 
环境搭建 ：配置 JDK（1.8+）、Tomcat（8.5+）、MySQL（5.7+）， IDE 用 IDEA，导入 SSM 核心依赖（Spring、SpringMVC、MyBatis）、数据库连接池（Druid）、数据校验（JSR303）等 Jar 包。 
数据库设计 ：核心表 4 张，字段精简够用即可，后续可扩展 
user（用户表）：id、用户名、密码（加密存储）、手机号、邮箱、身份（普通用户 / 管理员）、注册时间 
pet（宠物表）：id、宠物名称、品种、年龄、性别、健康状态、领养状态、宠物照片路径、介绍、发布时间 
adopt（领养申请表）：id、用户 id、宠物 id、申请时间、审核状态、审核时间、审核备注 
admin（管理员表，可合并到 user 表用身份区分，简化设计）：id、管理员账号、加密密码 
二、核心功能开发（从登录切入，按流程推进） 
1. 登录模块（前后端联动核心） 
（1）前端页面（登录界面） 
页面结构：用户名输入框、密码输入框、身份选择（普通用户 / 管理员）、登录按钮、注册跳转链接、忘记密码链接（可选）。 
核心操作： 
表单校验：JS 判断用户名 / 密码非空，手机号 / 账号格式合规，避免空提交。 
异步提交：用 Ajax 发送 POST 请求，携带账号、加密后密码、身份参数，请求后端登录接口（如 /user/login ）。 
结果处理：登录成功则根据身份跳转（用户→首页，管理员→后台管理页）；失败则弹窗提示错误（账号密码错 / 身份不匹配）。 
优化点：密码用 MD5 简单加密后再传输，页面加基础样式（Bootstrap 快速美化，适配不同设备）。 
（2）后端接口（登录逻辑） 
分层实现（MVC）： 
Controller 层：接收前端参数，调用 Service 层方法，返回登录结果（成功 / 失败信息 + 跳转路径）。 
Service 层：核心逻辑 —— 根据账号 + 身份查询数据库，对比加密后密码是否一致；一致则生成 Session 存储用户信息（避免重复登录），不一致则返回失败。 
Dao 层（Mapper）：写 MyBatis 映射 SQL，按账号 + 身份查询用户（ select * from user where username=? and role=? ）。 
关键注意：密码不能明文存储，新增用户时用 MD5 加密，登录时对前端传的密码同样加密后再和数据库对比。 
2. 注册模块（配套登录，用户入口） 
前端：注册表单（用户名、密码、确认密码、手机号、邮箱），校验密码一致性、手机号 / 邮箱唯一性（Ajax 异步请求后端查重接口）。 
后端：接收参数→校验用户名 / 手机号是否已存在→密码加密→插入 user 表→返回注册成功，跳转登录页。 
3. 普通用户核心功能 
（1）首页模块 
展示内容：轮播图（宠物推荐）、宠物列表（分页展示，带筛选功能：品种、年龄、领养状态）、宠物详情跳转链接。 
核心接口：宠物列表查询接口（分页 + 条件筛选）、宠物详情查询接口。 
（2）宠物详情模块 
展示宠物完整信息（照片、品种、健康等），新增 “申请领养” 按钮（仅登录用户可见，未登录跳转登录页）。 
领养申请：点击按钮跳转申请表单，填写申请理由（可选），提交后插入 adopt 表，状态设为 “待审核”。 
（3）用户中心模块 
个人信息管理：查看 / 修改手机号、邮箱、密码（需验证原密码）。 
领养记录管理：查看自己的所有申请，展示宠物信息、申请状态（待审核 / 通过 / 驳回）、审核备注。 
4. 管理员核心功能（后台管理页） 
（1）宠物管理 
功能：新增宠物（上传照片、填写基础信息）、编辑宠物信息、删除宠物、修改宠物领养状态（待领养 / 已领养）。 
关键：宠物照片上传 —— 前端用 file 控件选择照片，后端接收文件，存储到项目静态资源目录，数据库只存照片路径（如 /static/pet/1.jpg ）。 
（2）领养审核管理 
展示所有领养申请，按审核状态筛选（待审核 / 已审核），管理员可查看申请详情，点击 “通过”/“驳回”，修改 adopt 表的审核状态和备注，同步更新 pet 表的领养状态（通过则设为 “已领养”）。 
（3）用户管理（管理员专属） 
查看所有普通用户列表，可禁用违规用户（新增用户表 “状态” 字段，禁用后无法登录）、重置用户密码（加密后更新）。

### 项目概述

基于 JavaWeb 技术的宠物领养管理系统，实现用户注册登录、宠物浏览、领养申请、后台管理等功能。

### 技术栈

- 后端：Spring + SpringMVC + MyBatis（SSM）
- 前端：HTML + CSS + JavaScript + Bootstrap
- 数据库：MySQL 8.0
- 服务器：Tomcat 8.5（Docker 部署）
- 架构：MVC 分层架构

### 核心功能

**用户模块：**
- 用户注册（表单校验）
- 登录（角色选择：用户/管理员）
- 个人信息管理
- 密码修改

**宠物模块：**
- 宠物列表（分页展示）
- 条件筛选（品种、领养状态）
- 宠物详情查看
- 图片上传

**领养模块：**
- 提交领养申请
- 查看申请记录
- 申请状态跟踪

**管理员模块：**
- 数据统计面板
- 宠物增删改查
- 领养申请审核（通过/驳回）
- 用户管理（启用/禁用/重置密码）

### 数据库设计

**数据表：**
- `user` - 用户表（id, username, password, phone, email, role, status, create_time）
- `pet` - 宠物表（id, name, breed, age, gender, health, adopt_status, photo, description, create_time）
- `adopt` - 领养申请表（id, user_id, pet_id, reason, status, remark, apply_time, audit_time）
- `operation_log` - 操作日志表（id, user_id, username, operation, module, detail, ip, status, create_time）

### 安全特性

- 密码安全：后端使用 BCrypt 加密存储（cost factor=12）
- 操作日志：记录用户登录、注册、修改等关键操作

### API 接口

**用户接口：**
- POST `/api/user/login` - 用户登录
- POST `/api/user/register` - 用户注册
- GET `/api/user/{id}` - 获取用户信息
- PUT `/api/user/update` - 更新个人信息
- GET `/api/user/list` - 用户列表（管理员）
- PUT `/api/user/status/{id}` - 切换用户状态（管理员）
- PUT `/api/user/reset/{id}` - 重置密码（管理员）

**宠物接口：**
- GET `/api/pet/list` - 宠物列表（分页）
- GET `/api/pet/{id}` - 宠物详情
- POST `/api/pet/add` - 添加宠物（管理员）
- PUT `/api/pet/update` - 更新宠物（管理员）
- DELETE `/api/pet/{id}` - 删除宠物（管理员）
- POST `/api/pet/upload` - 上传宠物图片

**领养接口：**
- POST `/api/adopt/apply` - 提交申请
- GET `/api/adopt/user/{userId}` - 用户申请记录
- GET `/api/adopt/list` - 所有申请（管理员）
- PUT `/api/adopt/audit/{id}` - 审核申请（管理员）

**日志接口：**
- GET `/api/log/list` - 操作日志列表（管理员）
- GET `/api/log/user/{userId}` - 用户操作日志

详细 API 文档请参考 [docs/API.md](docs/API.md)
