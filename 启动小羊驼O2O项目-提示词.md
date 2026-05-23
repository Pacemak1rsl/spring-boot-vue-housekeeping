# 小羊驼 O2O 项目启动提示词

请将以下内容复制给 AI Agent（如 Claude Code、Cursor 等），它会帮你在本机启动项目。

---

## 项目启动提示词（复制以下全部内容给 AI）

```
我拿到了一个 Spring Boot + Vue 的 O2O 项目文件夹，请你帮我在这台电脑上启动它。

## 项目结构

项目根目录下包含：
- xiaoyangtuo-o2o-user-server/   后端 Spring Boot 3 项目
- alpaca-o2o-web/                前端 Vue 3 项目
- apache-maven-3.9.9/            Maven 构建工具（已携带）
- .tools/jdk17_extracted/        JDK 17（已携带）
- redis/install/                 Redis（已携带）
- scripts/                       启动脚本
  - start-user-backend.ps1       后端启动脚本
  - start-frontend.ps1           前端启动脚本
  - init-user-db.ps1             数据库初始化脚本
- xiaoyangtuo_o2o-20260510-193700.sql  完整的数据库导出文件（22张表+数据）

## 环境要求

本机需要提前安装：
- MySQL 8.0（root 密码设置为 123456，与项目配置一致）
- Node.js 18+（前端需要 npm）

JDK 17 和 Maven 项目文件夹里已经带了，不需要额外安装。

## 启动步骤

### 第一步：导入数据库

找到项目根目录下的 SQL 文件，用以下命令导入 MySQL：

```powershell
mysql -u root -p < "项目根目录路径\xiaoyangtuo_o2o-20260510-193700.sql"
```

如果 MySQL root 密码不是 123456，导入后需要设置环境变量告诉后端：

```powershell
$env:DB_PASSWORD = "你的MySQL密码"
```

### 第二步：启动后端

打开 PowerShell，进入项目根目录，执行：

```powershell
.\scripts\start-user-backend.ps1 -DbPassword "123456" -SkipBuild
```

脚本会自动：
1. 检测并连接 Redis（如果没启动会自动启动项目自带的 Redis）
2. 检查数据库是否就绪
3. 启动后端（端口 8080）

看到 "Started O2oApplication" 就说明后端启动成功。

如果 MySQL 密码不是 123456，替换命令中的密码：
```powershell
.\scripts\start-user-backend.ps1 -DbPassword "你的密码" -SkipBuild
```

### 第三步：启动前端

新开一个 PowerShell 窗口，进入项目根目录，执行：

```powershell
.\scripts\start-frontend.ps1
```

看到 "http://127.0.0.1:5173/" 就说明前端启动成功。

## 访问地址

| 端 | 地址 | 账号 | 密码 |
|----|------|------|------|
| 用户端 | http://127.0.0.1:5173 | 13800000001 | 123456 |
| 商家端 | http://127.0.0.1:5173/merchant/login | merchant01 | merchant123 |
| 管理员端 | http://127.0.0.1:5173/admin/login | admin | 123456 |
| Swagger 文档 | http://127.0.0.1:8080/swagger-ui.html | — | — |

## 可能遇到的问题

1. **前端启动报错找不到 npm**：需要安装 Node.js，去 https://nodejs.org 下载 LTS 版本
2. **后端启动报错数据库连接失败**：检查 MySQL 是否启动，密码是否正确
3. **地图显示空白**：高德地图 Key 的域名白名单需要包含 localhost
4. **Redis 连接失败**：脚本会自动启动自带的 Redis，如果失败可以加 -SkipRedis 跳过

## 注意事项

- 所有命令需在项目根目录下执行
- 前端和后端需要分别在两个 PowerShell 窗口中运行
- 数据库只需导入一次，之后直接启动后端和前端即可
- 项目默认 MySQL 密码是 123456，如果你的密码不同，记得替换命令中的密码
```
