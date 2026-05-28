# ShortLink - 短链接 SaaS 服务平台

基于 Spring Cloud 微服务架构的短链接生成与数据分析平台，支持多租户、链路分析、流量控制和大规模数据分片。

## 项目结构

```
shortlink/
├── admin/           # 管理模块 (端口 8002) - 用户/分组管理，后台门面
├── project/         # 核心模块 (端口 8001) - 短链接生成、重定向、分析
├── gateway/         # 网关模块 (端口 8000) - 统一入口，认证路由
├── aggregation/     # 聚合模块 (端口 8003) - 一体化部署
├── console-vue/     # 前端控制台 - Vue 3 + Element Plus
└── resources/       # 数据库初始化脚本
```

## 技术栈

| 层级 | 技术 |
|------|------|
| 后端框架 | Spring Boot 3.0.7, Spring Cloud 2022.0.3 |
| 服务发现 | Nacos |
| API 网关 | Spring Cloud Gateway |
| ORM | MyBatis-Plus 3.5.3.1 |
| 数据库 | MySQL 8.x + ShardingSphere 5.3.2 (16 分片) |
| 缓存 | Redis + Redisson 3.21.3 |
| 消息队列 | Redis Streams |
| 限流 | Sentinel |
| 远程调用 | OpenFeign + LoadBalancer |
| 前端 | Vue 3, Vite 4, Element Plus, ECharts |

## 核心功能

- **短链接生成** — MurmurHash + Base62 编码，布隆过滤器防冲突
- **短链接跳转** — Redis 缓存 + 布隆过滤器 + 数据库三级查找，302 重定向
- **分析系统** — PV/UV/UIP、地区分布、设备/浏览器/操作系统/网络、小时/星期趋势
- **异步统计** — Redis Streams 消息管道，消费端写入多维度统计表
- **多租户** — 用户注册登录，分组管理，独立空间
- **回收站** — 软删除机制，支持恢复和彻底删除
- **批量操作** — 批量生成短链接，Excel 导出
- **流量控制** — 基于 Lua 脚本的用户级限流 + Sentinel QPS 限制
- **部署模式** — 支持微服务分离部署或一体化聚合部署

## 架构

```
Vue SPA → Gateway (8000) → Admin (8002) → Feign → Project (8001)
                              ↓                        ↓
                           Redis                    MySQL (Sharding)
                           Nacos                    Redis Streams
```

或者一体化部署：

```
Vue SPA → Gateway (8000) → Aggregation (8003, 合并 Admin + Project)
```

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- Redis 6.0+
- Nacos 2.x
- Node.js 18+ (前端)

### 后端

```bash
# 1. 初始化数据库
mysql -u root -p < resources/database/link.sql

# 2. 修改各模块 application.yaml 中的数据库、Redis、Nacos 连接信息

# 3. 编译打包
mvn clean package -DskipTests

# 4. 启动服务 (按顺序)
java -jar gateway/target/shortlink-gateway.jar
java -jar admin/target/shortlink-admin.jar
java -jar project/target/shortlink-project.jar
```

### 前端

```bash
cd console-vue
npm install
npm run dev
```

## License

MIT
