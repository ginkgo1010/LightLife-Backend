# LightLife Backend - 轻记生活后端服务

## 项目简介
这是一个基于 Spring Boot 3 + MyBatis Plus 的生活记录应用后端服务，提供用户管理、记账、身体管理、待办事项等功能。

## 技术栈
- **框架**: Spring Boot 3.2.0
- **ORM**: MyBatis Plus 3.5.5
- **数据库**: MySQL 8.0+
- **认证**: JWT (jjwt 0.12.3)
- **构建工具**: Maven
- **Java版本**: JDK 17

## 项目结构
LightLife-Backend/
├── src/
│   └── main/
│       ├── java/com/lightlife/
│       │   ├── LightLifeApplication.java          ✅ 启动类
│       │   ├── common/
│       │   │   ├── Result.java                     ✅ 统一返回结果
│       │   │   ├── JwtUtil.java                    ✅ JWT工具类
│       │   │   └── GlobalExceptionHandler.java     ✅ 全局异常处理
│       │   ├── config/
│       │   │   ├── MybatisPlusConfig.java          ✅ MyBatis Plus配置
│       │   │   ├── WebMvcConfig.java              ✅ Web MVC配置
│       │   │   ├── CorsConfig.java                ✅ 跨域配置
│       │   │   └── MyMetaObjectHandler.java       ✅ 自动填充处理器
│       │   ├── interceptor/
│       │   │   └── JwtInterceptor.java            ✅ JWT认证拦截器
│       │   ├── entity/
│       │   │   ├── User.java                       ✅ 用户实体
│       │   │   ├── Bill.java                       ✅ 账目实体
│       │   │   ├── Category.java                   ✅ 分类实体
│       │   │   ├── Asset.java                      ✅ 资产实体
│       │   │   ├── WeightRecord.java              ✅ 体重记录实体
│       │   │   ├── FoodRecord.java                ✅ 饮食记录实体
│       │   │   ├── DietPreset.java                ✅ 饮食预设实体
│       │   │   ├── Todo.java                       ✅ 待办事项实体
│       │   │   └── Countdown.java                  ✅ 倒数日实体
│       │   ├── mapper/                             ✅ 9个Mapper接口
│       │   ├── service/                            ✅ 9个Service接口
│       │   ├── service/impl/                       ✅ 9个Service实现类
│       │   ├── controller/                         ✅ 9个Controller
│       │   ├── dto/
│       │   │   ├── LoginDTO.java                   ✅ 登录DTO
│       │   │   └── RegisterDTO.java                ✅ 注册DTO
│       │   └── vo/
│       │       └── LoginVO.java                    ✅ 登录VO
│       └── resources/
│           ├── application.yml                     ✅ 配置文件
│           └── sql/
│               └── init.sql                        ✅ 数据库初始化脚本
├── pom.xml                                         ✅ Maven配置
└── README.md                                       ✅ 项目说明文档
