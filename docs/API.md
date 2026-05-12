# 宠物领养平台 API 文档

## 基础信息

- 基础路径: `/api`
- 响应格式: JSON
- 字符编码: UTF-8

## 通用响应格式

```json
{
  "code": 200,      // 200成功，其他失败
  "msg": "success", // 提示信息
  "data": {}        // 响应数据
}
```

## 分页响应格式

```json
{
  "code": 200,
  "data": {
    "list": [],     // 数据列表
    "total": 100,   // 总记录数
    "page": 1,      // 当前页
    "size": 10      // 每页条数
  }
}
```

---

## 用户模块 `/user`

### 登录
- **POST** `/user/login`
- **请求体**:
```json
{
  "username": "string",
  "password": "string",
  "role": 0  // 0:普通用户 1:管理员
}
```
- **响应**: `{ id, username, role }`

### 登出
- **POST** `/user/logout`

### 获取会话信息
- **GET** `/user/session`
- **响应**: `{ id, username, role }` 或错误

### 注册
- **POST** `/user/register`
- **请求体**:
```json
{
  "username": "string (2-20字符)",
  "password": "string (6位以上)",
  "phone": "string (可选)",
  "email": "string (可选)"
}
```

### 获取用户信息
- **GET** `/user/{id}`
- **响应**: User对象（不含密码）

### 更新用户信息
- **PUT** `/user/update`
- **请求体**: User对象

### 用户列表（管理员）
- **GET** `/user/list?page=1&size=10`
- **响应**: 分页用户列表

### 更新用户状态（管理员）
- **PUT** `/user/status/{id}?status=0`
- **参数**: status - 0禁用 1启用

### 重置密码（管理员）
- **PUT** `/user/reset/{id}`
- **说明**: 重置为默认密码123456

---

## 宠物模块 `/pet`

### 宠物列表
- **GET** `/pet/list?page=1&size=10&keyword=&adoptStatus=`
- **参数**:
  - keyword: 搜索关键词（名称/品种）
  - adoptStatus: 0待领养 1已领养

### 宠物详情
- **GET** `/pet/{id}`

### 添加宠物（管理员）
- **POST** `/pet/add`
- **请求体**:
```json
{
  "name": "string",
  "breed": "string",
  "age": 0,
  "gender": "公/母",
  "health": "string",
  "photo": "string (图片路径)",
  "description": "string"
}
```

### 更新宠物（管理员）
- **PUT** `/pet/update`
- **请求体**: Pet对象

### 删除宠物（管理员）
- **DELETE** `/pet/{id}`

### 上传图片（管理员）
- **POST** `/pet/upload`
- **Content-Type**: multipart/form-data
- **参数**: file - 图片文件
- **响应**: `{ "data": "/uploads/xxx.jpg" }`

---

## 领养模块 `/adopt`

### 提交领养申请
- **POST** `/adopt/apply`
- **请求体**:
```json
{
  "userId": 0,
  "petId": 0,
  "reason": "string (领养理由)"
}
```

### 我的领养申请
- **GET** `/adopt/my/{userId}?page=1&size=10`

### 领养申请列表（管理员）
- **GET** `/adopt/list?page=1&size=10&status=`
- **参数**: status - 0待审核 1已通过 2已驳回

### 审核领养申请（管理员）
- **PUT** `/adopt/audit/{id}`
- **请求体**:
```json
{
  "status": 1,        // 1通过 2驳回
  "remark": "string"  // 审核备注
}
```
- **说明**: 审核通过时会自动创建回访任务（预计回访日期为7天后），整个过程在同一事务中完成

---

## 回访任务模块 `/visit`

### 获取回访任务详情
- **GET** `/visit/{id}`
- **响应**: VisitTask对象

### 根据领养ID获取回访任务
- **GET** `/visit/adopt/{adoptId}`
- **响应**: VisitTask对象

### 回访任务列表（管理员）
- **GET** `/visit/list?page=1&size=10&status=`
- **参数**: status - 0待回访 1已完成 2已取消

### 用户回访任务列表
- **GET** `/visit/user/{userId}?page=1&size=10`

### 完成回访（管理员）
- **PUT** `/visit/complete/{id}`
- **请求体**:
```json
{
  "petHealth": "健康/良好/一般/需治疗",
  "careScore": 5,         // 1-5分
  "visitRemark": "string" // 回访备注
}
```

---

## 领养评价模块 `/review`

### 获取评价详情
- **GET** `/review/{id}`
- **响应**: AdoptReview对象

### 根据领养ID获取评价
- **GET** `/review/adopt/{adoptId}`
- **响应**: AdoptReview对象或null

### 提交领养评价
- **POST** `/review/submit`
- **请求体**:
```json
{
  "adoptId": 0,
  "userId": 0,
  "score": 5,         // 1-5分
  "content": "string" // 评价内容
}
```
- **说明**: 评价提交后自动更新宠物表的"领养好评率"字段（好评数/总评价数，保留两位小数）

### 用户评价列表
- **GET** `/review/user/{userId}?page=1&size=10`

### 宠物评价列表
- **GET** `/review/pet/{petId}?page=1&size=10`

### 好评列表（领养故事）
- **GET** `/review/good?page=1&size=10`
- **说明**: 获取评分4分及以上的评价，按评价时间倒序排列，用于首页"领养故事"板块展示

---

## 操作日志模块 `/log`

### 日志列表（管理员）
- **GET** `/log/list?page=1&size=20&module=&operation=`
- **参数**:
  - module: USER/PET/ADOPT
  - operation: LOGIN/LOGOUT/REGISTER等

### 用户操作日志
- **GET** `/log/user/{userId}?page=1&size=20`

---

## 数据模型

### User 用户
| 字段 | 类型 | 说明 |
|------|------|------|
| id | Integer | 用户ID |
| username | String | 用户名 |
| phone | String | 手机号 |
| email | String | 邮箱 |
| role | Integer | 0普通用户 1管理员 |
| status | Integer | 0禁用 1正常 |
| registerTime | Date | 注册时间 |

### Pet 宠物
| 字段 | 类型 | 说明 |
|------|------|------|
| id | Integer | 宠物ID |
| name | String | 名称 |
| breed | String | 品种 |
| age | Integer | 年龄 |
| gender | String | 性别 |
| health | String | 健康状况 |
| adoptStatus | Integer | 0待领养 1已领养 |
| photo | String | 图片路径 |
| description | String | 描述 |
| goodReviewRate | BigDecimal | 领养好评率 |
| reviewCount | Integer | 总评价数 |
| goodReviewCount | Integer | 好评数 |
| createTime | Date | 创建时间 |

### Adopt 领养申请
| 字段 | 类型 | 说明 |
|------|------|------|
| id | Integer | 申请ID |
| userId | Integer | 用户ID |
| petId | Integer | 宠物ID |
| reason | String | 领养理由 |
| status | Integer | 0待审核 1通过 2驳回 |
| remark | String | 审核备注 |
| applyTime | Date | 申请时间 |
| auditTime | Date | 审核时间 |

### OperationLog 操作日志
| 字段 | 类型 | 说明 |
|------|------|------|
| id | Integer | 日志ID |
| userId | Integer | 用户ID |
| username | String | 用户名 |
| module | String | 模块 |
| operation | String | 操作类型 |
| detail | String | 详细信息 |
| ip | String | 操作IP |
| status | Integer | 0失败 1成功 |
| createTime | Date | 创建时间 |

---

## 操作类型说明

| 操作 | 说明 |
|------|------|
| LOGIN | 用户登录 |
| LOGOUT | 用户登出 |
| REGISTER | 用户注册 |
| UPDATE_PROFILE | 更新个人信息 |
| UPDATE_STATUS | 更新用户状态 |
| RESET_PASSWORD | 重置密码 |
| ADD_PET | 添加宠物 |
| UPDATE_PET | 更新宠物 |
| DELETE_PET | 删除宠物 |
| APPLY_ADOPT | 申请领养 |
| AUDIT_ADOPT | 审核领养 |
