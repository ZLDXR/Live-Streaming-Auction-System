# 实时竞拍大师 - 抖音电商直播竞拍全栈系统

高并发场景下的直播竞拍全栈解决方案，支持单直播间1000+用户同时在线，出价毫秒级同步。

## 技术栈
- 前端：React 18 + TypeScript + Vite + Zustand + Socket.io-client + Ant Design Mobile
- 后端：Java 17 + Spring Boot 3.2 + MyBatis-Plus + Redisson
- 数据库：MySQL 8.0
- 缓存：Redis 7.x + Caffeine 两级缓存

## 核心特性
- 0元起拍、固定加价幅度、封顶价自动成交
- 结束前出价自动延时10-30秒
- 主播随时取消异常竞拍
- Socket.io心跳保活，网络波动自动重连
- 房间级WebSocket消息隔离
- Redisson分布式锁保障出价幂等性，绝对不重复扣款

## 项目目录
```
Live-Streaming-Auction-System/
├── frontend/                          # React移动端H5前端项目
│   ├── public/                        # 静态资源目录
│   ├── src/
│   │   ├── components/                # 公共可复用组件库
│   │   ├── pages/                      # 业务页面：直播间、商品列表、个人中心等
│   │   ├── stores/                     # Zustand全局状态管理
│   │   ├── services/                   # API请求封装 + Socket.io连接管理
│   │   ├── types/                      # TypeScript全局类型定义
│   │   └── utils/                      # 工具函数：防抖、倒计时格式化等
│   ├── package.json
│   ├── vite.config.ts
│   └── tsconfig.json
├── backend/                           # Spring Boot后端服务项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/auction/livestream/
│   │   │   │   ├── config/            # Spring配置类：Socket.io、Redis、MyBatis-Plus
│   │   │   │   ├── controller/        # RESTful API控制器层
│   │   │   │   ├── service/           # 业务逻辑接口层
│   │   │   │   │   └── impl/          # 业务逻辑实现层
│   │   │   │   ├── entity/            # MySQL数据库实体类
│   │   │   │   ├── mapper/            # MyBatis-Plus Mapper接口
│   │   │   │   ├── websocket/         # Socket.io消息事件处理、房间管理
│   │   │   │   ├── dto/               # 数据传输对象
│   │   │   │   ├── vo/                # 视图展示对象
│   │   │   │   ├── exception/         # 自定义业务异常类
│   │   │   │   └── util/              # 公共工具类
│   │   │   └── resources/
│   │   │       ├── mapper/             # MyBatis XML映射文件
│   │   │       ├── application.yml     # 主配置文件
│   │   │       └── logback-spring.xml  # 日志配置
│   │   └── test/                       # JUnit 5单元测试代码
│   └── pom.xml
├── docs/                              # 项目文档目录：需求说明、评测机制等
├── docker-compose.yml                  # 本地开发环境容器编排
├── .gitignore
└── README.md
```

## 快速开始
```bash
# 1. 启动本地MySQL和Redis
docker-compose up -d

# 2. 后端启动：进入backend目录 mvn spring-boot:run
# 3. 前端启动：进入frontend目录 npm install && npm run dev
```
