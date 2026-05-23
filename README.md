# 基于SpringBoot和Vue的家政服务平台

一个完整的家政服务O2O平台，采用前后端分离架构，包含用户端、商家端、管理员端三套独立前端，支持服务浏览、在线下单、订单管理、评价体系、优惠券、在线聊天等核心业务功能。

## 功能概览

### 用户端功能

| 模块 | 功能 | 说明 |
|------|------|------|
| 账号管理 | 注册登录 | 手机号+密码注册登录，JWT令牌认证 |
| 首页展示 | 轮播图/分类/推荐 | 首页轮播图、服务分类导航、热门推荐 |
| 服务浏览 | 列表/详情/搜索 | 分类筛选、关键词搜索、价格排序、服务详情 |
| 在线下单 | 地址/时间/优惠 | 选择服务地址、预约时间、使用优惠券、备注说明 |
| 模拟支付 | 余额支付 | 平台余额模拟支付，支付成功自动更新订单状态 |
| 订单管理 | 列表/详情/跟踪 | 订单列表、订单详情、订单跟踪、取消订单 |
| 评价系统 | 评分/文字评价 | 多维度评分（服务/态度/守时）、文字评价、图片上传 |
| 地址管理 | 增删改查 | 新增/编辑/删除地址、设置默认地址 |
| 优惠券 | 领取/使用 | 领取平台优惠券、下单时自动抵扣 |
| 在线咨询 | 实时聊天 | 与商家实时在线沟通 |
| 个人中心 | 信息/统计 | 个人信息编辑、订单统计、收藏服务 |

### 商家端功能

| 模块 | 功能 | 说明 |
|------|------|------|
| 商家登录 | 账号密码 | 商家账号登录，独立权限管理 |
| 入驻申请 | 资质提交 | 提交营业执照、经营资质，等待管理员审核 |
| 数据概览 | 统计面板 | 今日订单数、收入金额、服务数量、订单趋势图 |
| 店铺管理 | 信息编辑 | 店铺名称、Logo、封面、简介、营业时间、服务区域 |
| 服务管理 | 发布/上下架 | 发布新服务、编辑服务信息、上架/下架操作 |
| 订单处理 | 接单/完成 | 查看订单详情、接单处理、标记完成、取消订单 |
| 评价管理 | 查看/回复 | 查看用户评价、回复评价内容 |
| 优惠券管理 | 创建/发放 | 创建优惠券、设置金额和条件、发放给用户 |
| 数据统计 | 图表分析 | 收入趋势图、订单分析、热门服务统计 |
| 在线咨询 | 实时聊天 | 与用户实时在线沟通 |
| 账号设置 | 信息/密码 | 修改商家信息、修改登录密码 |

### 管理员端功能

| 模块 | 功能 | 说明 |
|------|------|------|
| 管理员登录 | 账号密码 | 管理员账号登录，最高权限 |
| 数据概览 | 平台统计 | 平台核心指标、待审核数量、订单趋势图、收入统计 |
| 用户管理 | 列表/状态 | 用户列表、启用/禁用用户账号 |
| 商家审核 | 入驻审批 | 审核商家入驻申请、通过/驳回操作 |
| 商家管理 | 列表/状态 | 商家列表、状态管理、查看详情 |
| 分类管理 | 增删改查 | 服务分类的增删改查、排序设置 |
| 服务审核 | 发布审核 | 审核商家发布的服务、通过/驳回操作 |
| 服务管理 | 平台服务 | 管理平台所有服务、上下架操作 |
| 订单管理 | 列表/详情 | 订单列表、订单详情、标记异常、退款处理 |
| 评价管理 | 列表/状态 | 评价列表、隐藏/恢复评价 |
| 优惠券管理 | 平台券 | 创建平台优惠券、管理发放 |
| 财务报表 | 收入统计 | 收入统计、明细查询、导出报表 |
| 平台公告 | 发布管理 | 发布/编辑/启用/停用公告 |
| 轮播图管理 | 增删改查 | 首页轮播图的增删改查、排序 |
| 管理员账号 | 账号管理 | 管理员账号的增删改查 |
| 系统配置 | 参数设置 | 平台参数配置、第三方服务配置 |
| 操作日志 | 日志查询 | 管理员操作日志记录和查询 |

## 技术栈

### 前端技术

| 技术 | 版本 | 说明 |
|------|------|------|
| Vue 3 | 3.5 | 渐进式JavaScript框架 |
| Vite | 5.4 | 下一代前端构建工具 |
| Element Plus | 2.11 | Vue 3组件库 |
| Pinia | 3.0 | Vue状态管理 |
| Vue Router | 4.6 | Vue路由管理 |
| Axios | 1.15 | HTTP请求库 |
| ECharts | 5.5 | 数据可视化图表 |

### 后端技术

| 技术 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 3.2.5 | Java后端框架 |
| MyBatis-Plus | 3.5.6 | ORM框架 |
| JWT (JJWT) | 0.12.5 | 身份认证 |
| SpringDoc | 2.5 | Swagger接口文档 |
| MySQL | 8.0 | 关系型数据库 |
| Redis | 5.0+ | 缓存数据库 |
| Maven | 3.9.9 | 项目构建工具 |
| JDK | 17 | Java开发环境 |

## 项目结构

```
Spring Boot+Vue/
├── xiaoyangtuo-o2o-user-server/    # 后端Spring Boot项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/xiaoyangtuo/o2o/
│   │   │   │   ├── controller/     # 控制器层
│   │   │   │   ├── service/        # 业务逻辑层
│   │   │   │   ├── mapper/         # 数据访问层
│   │   │   │   ├── entity/         # 实体类
│   │   │   │   ├── dto/            # 数据传输对象
│   │   │   │   ├── vo/             # 视图对象
│   │   │   │   ├── config/         # 配置类
│   │   │   │   ├── interceptor/    # 拦截器
│   │   │   │   └── util/           # 工具类
│   │   │   └── resources/
│   │   │       ├── application.yml # 应用配置
│   │   │       └── *.sql           # 数据库脚本
│   │   └── test/                   # 测试代码
│   └── pom.xml                     # Maven配置
├── alpaca-o2o-web/                 # 前端Vue项目
│   ├── src/
│   │   ├── api/                    # API接口
│   │   ├── components/             # 公共组件
│   │   ├── views/                  # 页面视图
│   │   │   ├── admin/              # 管理员端页面
│   │   │   ├── merchant/           # 商家端页面
│   │   │   └── *.vue               # 用户端页面
│   │   ├── stores/                 # Pinia状态管理
│   │   ├── router/                 # 路由配置
│   │   ├── utils/                  # 工具函数
│   │   └── App.vue                 # 根组件
│   ├── public/                     # 静态资源
│   ├── index.html                  # 入口HTML
│   ├── package.json                # 依赖配置
│   └── vite.config.js              # Vite配置
├── docker-compose.yml              # Docker配置
├── uploads/                        # 文件上传目录
├── CLAUDE.md                       # AI协作规范
└── README.md                       # 项目说明
```

## 环境要求

### 必需环境

| 环境 | 版本 | 说明 |
|------|------|------|
| JDK | 17+ | Java开发环境（项目已内置） |
| Maven | 3.9+ | Java项目构建工具（项目已内置） |
| Node.js | 18+ | JavaScript运行环境 |
| npm | 10+ | Node包管理器 |
| MySQL | 8.0 | 关系型数据库 |
| Redis | 5.0+ | 缓存数据库 |

### 可选环境

| 环境 | 说明 |
|------|------|
| Docker | 用于运行MySQL和Redis容器 |
| Git | 版本控制工具 |

## 快速开始

### 1. 克隆项目

```bash
git clone https://github.com/Pacemak1rsl/spring-boot-vue-housekeeping.git
cd spring-boot-vue-housekeeping
```

### 2. 启动数据库服务

#### 方式一：使用Docker（推荐）

```bash
# 启动MySQL和Redis容器
docker-compose up -d

# 查看容器状态
docker-compose ps
```

#### 方式二：手动启动本地服务

确保以下服务正在运行：

- **MySQL**: `localhost:3306`
  - 用户名: `root`
  - 密码: `123456`
  - 数据库: `xiaoyangtuo_o2o`（会自动创建）

- **Redis**: `localhost:6379`
  - 无密码

### 3. 启动后端服务

```bash
# 进入后端项目目录
cd xiaoyangtuo-o2o-user-server

# Windows PowerShell
$env:JAVA_HOME = "..\.tools\jdk17_extracted\jdk-17.0.18+8"
..\apache-maven-3.9.9\bin\mvn.cmd spring-boot:run

# Windows Git Bash
JAVA_HOME="../.tools/jdk17_extracted/jdk-17.0.18+8" ../apache-maven-3.9.9/bin/mvn spring-boot:run

# Linux/Mac
export JAVA_HOME="../.tools/jdk17_extracted/jdk-17.0.18+8"
../apache-maven-3.9.9/bin/mvn spring-boot:run
```

后端启动成功后：
- 服务地址: `http://localhost:8080`
- Swagger文档: `http://localhost:8080/swagger-ui.html`

首次启动会自动：
- 创建数据库表结构
- 初始化演示数据
- 对明文密码进行BCrypt加密

### 4. 启动前端服务

```bash
# 进入前端项目目录（新终端）
cd alpaca-o2o-web

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

前端启动成功后：
- 用户端: `http://localhost:5173`
- 管理员端: `http://localhost:5173/admin/login`
- 商家端: `http://localhost:5173/merchant/login`

## 使用说明

### 演示账号

| 端 | 账号 | 密码 | 说明 |
|----|------|------|------|
| 用户端 | `13800000001` | `123456` | 普通用户账号 |
| 用户端 | `13800000002` | `123456` | 普通用户账号 |
| 用户端 | `13800000003` | `123456` | 普通用户账号 |
| 商家端 | `merchant01` | `merchant123` | 商家账号 |
| 商家端 | `merchant02` | `merchant123` | 商家账号 |
| 管理员端 | `admin` | `123456` | 管理员账号 |

### 用户端使用流程

1. **注册/登录**
   - 访问 `http://localhost:5173`
   - 使用手机号注册新账号或使用演示账号登录

2. **浏览服务**
   - 首页查看轮播图和推荐服务
   - 点击分类查看分类服务
   - 使用搜索功能查找特定服务

3. **下单购买**
   - 点击服务进入详情页
   - 点击"立即下单"进入订单确认页
   - 填写服务地址、预约时间、联系人信息
   - 选择优惠券（如有）
   - 提交订单

4. **完成支付**
   - 订单提交后跳转到支付页面
   - 选择"平台余额"支付方式
   - 点击"确认支付"完成支付

5. **订单管理**
   - 在"我的订单"查看所有订单
   - 查看订单详情和订单状态
   - 对已完成订单进行评价

### 商家端使用流程

1. **商家登录**
   - 访问 `http://localhost:5173/merchant/login`
   - 使用商家账号登录

2. **店铺管理**
   - 编辑店铺信息（名称、Logo、简介等）
   - 设置营业时间和服务区域

3. **服务管理**
   - 发布新服务（设置价格、描述、图片等）
   - 上架/下架服务
   - 编辑服务信息

4. **订单处理**
   - 查看新订单
   - 接单处理
   - 标记订单完成

5. **数据统计**
   - 查看今日订单和收入
   - 查看订单趋势图表

### 管理员端使用流程

1. **管理员登录**
   - 访问 `http://localhost:5173/admin/login`
   - 使用管理员账号登录

2. **商家审核**
   - 查看待审核的商家申请
   - 审核通过或驳回申请

3. **服务审核**
   - 查看待审核的服务
   - 审核通过或驳回服务

4. **平台管理**
   - 管理用户和商家账号
   - 管理服务分类
   - 查看订单和评价
   - 发布平台公告
   - 管理轮播图

## 数据库说明

### 数据库配置

- 数据库名: `xiaoyangtuo_o2o`
- 字符集: `utf8mb4`
- 排序规则: `utf8mb4_general_ci`

### 数据表结构

| 表名 | 说明 | 主要字段 |
|------|------|----------|
| `user` | 用户表 | id, phone, password, nickname, avatar |
| `user_address` | 用户地址表 | id, user_id, contact_name, phone, address |
| `merchant` | 商家表 | id, username, password, shop_name |
| `merchant_apply` | 商家入驻申请表 | id, merchant_id, status, reason |
| `shop` | 店铺表 | id, merchant_id, name, logo, description |
| `service_category` | 服务分类表 | id, name, icon, sort_order |
| `service_item` | 服务项目表 | id, shop_id, category_id, name, price |
| `service_option_config` | 服务选项配置表 | id, service_id, option_name, options |
| `orders` | 订单表 | id, order_no, user_id, service_id, status |
| `order_option` | 订单选项表 | id, order_id, option_name, option_value |
| `payment_record` | 支付记录表 | id, order_id, amount, pay_type, status |
| `refund_record` | 退款记录表 | id, order_id, amount, reason, status |
| `review` | 评价表 | id, order_id, user_id, score, content |
| `coupon` | 优惠券表 | id, name, amount, min_amount, start_time |
| `user_coupon` | 用户优惠券关联表 | id, user_id, coupon_id, status |
| `chat_message` | 聊天消息表 | id, sender_id, receiver_id, content |
| `banner` | 首页轮播图表 | id, title, image_url, link_url, sort_order |
| `notice` | 平台公告表 | id, title, content, status |
| `admin_user` | 管理员表 | id, username, password, role |
| `finance_record` | 财务记录表 | id, order_id, amount, type |
| `operation_log` | 操作日志表 | id, admin_id, action, detail |
| `system_config` | 系统配置表 | id, config_key, config_value |

### 订单状态流转

```
待支付 → 待接单 → 服务中 → 已完成 → 已评价
   ↓        ↓        ↓
 已取消   已取消   已取消
```

## 接口文档

### 接口规范

- 基础路径: `/api`
- 认证方式: `Authorization: Bearer <JWT Token>`
- 响应格式:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": {}
  }
  ```
- 分页响应:
  ```json
  {
    "code": 200,
    "message": "success",
    "data": {
      "records": [],
      "total": 100,
      "page": 1,
      "size": 10
    }
  }
  ```

### 接口分组

| 分组 | 路径前缀 | 说明 |
|------|----------|------|
| 用户接口 | `/api/user/*` | 用户相关接口 |
| 商家接口 | `/api/merchant/*` | 商家相关接口 |
| 管理接口 | `/api/admin/*` | 管理员相关接口 |
| 公共接口 | `/api/common/*` | 公共接口 |

### Swagger文档

启动后端服务后，访问以下地址查看完整接口文档：

```
http://localhost:8080/swagger-ui.html
```

## 项目构建

### 前端构建

```bash
cd alpaca-o2o-web

# 开发环境构建
npm run build

# 生产环境构建
npm run build --mode production
```

构建产物输出到 `dist/` 目录。

### 后端构建

```bash
cd xiaoyangtuo-o2o-user-server

# 清理并打包
../apache-maven-3.9.9/bin/mvn clean package

# 跳过测试打包
../apache-maven-3.9.9/bin/mvn clean package -DskipTests
```

构建产物输出到 `target/` 目录。

### Docker部署

```bash
# 构建并启动所有服务
docker-compose up -d --build

# 查看日志
docker-compose logs -f

# 停止服务
docker-compose down
```

## 常见问题

### 1. 后端启动失败

**问题**: 数据库连接失败

**解决**:
- 检查MySQL服务是否启动
- 检查数据库配置是否正确（`application.yml`）
- 确认数据库用户名和密码

### 2. 前端启动失败

**问题**: 依赖安装失败

**解决**:
```bash
# 清除缓存
npm cache clean --force

# 删除node_modules重新安装
rm -rf node_modules package-lock.json
npm install
```

### 3. 页面无法访问

**问题**: 前端启动后页面空白

**解决**:
- 检查后端服务是否启动
- 检查浏览器控制台是否有错误
- 清除浏览器缓存

### 4. 登录失败

**问题**: 账号密码错误

**解决**:
- 使用演示账号登录
- 检查账号是否被禁用
- 查看后端日志排查问题

## 开发说明

### 代码规范

- 前端遵循Vue 3官方风格指南
- 后端遵循阿里巴巴Java开发手册
- 使用ESLint进行前端代码检查
- 使用Checkstyle进行后端代码检查

### 分支管理

- `master`: 主分支，稳定版本
- `develop`: 开发分支
- `feature/*`: 功能分支
- `hotfix/*`: 紧急修复分支

### 提交规范

```
<type>(<scope>): <subject>

<body>

<footer>
```

类型说明：
- `feat`: 新功能
- `fix`: 修复bug
- `docs`: 文档更新
- `style`: 代码格式调整
- `refactor`: 代码重构
- `test`: 测试相关
- `chore`: 构建/工具相关

## 更新日志

### v1.0.0 (2026-05-24)

- 完成用户端所有功能
- 完成商家端所有功能
- 完成管理员端所有功能
- 完成后端API接口
- 完成数据库设计
- 完成项目文档

## 许可证

本项目仅供学习交流使用。

## 联系方式

如有问题或建议，请提交Issue或PullRequest。

## 致谢

感谢以下开源项目：

- [Vue.js](https://vuejs.org/)
- [Element Plus](https://element-plus.org/)
- [Spring Boot](https://spring.io/projects/spring-boot)
- [MyBatis-Plus](https://baomidou.com/)
