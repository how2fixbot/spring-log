# Spring Boot 多日志文件配置示例

本项目演示了如何在Spring Boot中实现多日志文件配置，支持将指定包、类的日志输出到独立的日志文件，方便日志分类管理和问题排查。

## 功能特性
- ✅ 支持包级和类级别的日志路由配置
- ✅ 不同模块日志独立输出到不同文件，无重复日志
- ✅ 生产级日志配置（按天滚动、单文件100MB、保留30天历史、自动压缩）
- ✅ 配置修改支持热更新，无需重启应用（60秒自动刷新）
- ✅ 日志级别可通过application.yml动态配置

## 项目结构
```
spring-log/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── log/
│   │   │               ├── SpringLogApplication.java      # 启动类
│   │   │               ├── controller/                    # 控制器层
│   │   │               │   └── TestController.java
│   │   │               └── service/                     # 服务层
│   │   │                   └── UserService.java
│   │   └── resources/
│   │       ├── application.yml                          # Spring Boot配置
│   │       └── logback-spring.xml                         # Logback核心配置
│   └── test/
│       └── java/
│           └── com/
│               └── example/
│                   └── log/
│                       └── LogConfigurationTest.java      # 日志配置测试
└── pom.xml                                               # Maven配置
```

## 日志输出说明
日志文件默认生成在项目根目录下的`logs`目录中：
| 日志文件 | 说明 |
|---------|------|
| `root.log` | 全局根日志，包含所有未单独配置的日志 |
| `controller.log` | 控制器层（com.example.log.controller包下所有类）的日志 |
| `service.log` | 服务层（com.example.log.service包下除UserService外的所有类）的日志 |
| `special-class.log` | 特定类（UserService）的独立日志 |

## 快速开始

### 1. 环境要求
- JDK 17+
- Maven 3.6+

### 2. 运行测试
```bash
mvn test -Dtest=LogConfigurationTest
```
测试运行成功后，会在`logs`目录下生成对应的日志文件，验证日志是否正确输出。

### 3. 启动应用
```bash
mvn spring-boot:run
```
启动成功后访问：http://localhost:8080/test/log ，即可触发日志输出。

### 4. 验证热更新
修改`logback-spring.xml`配置，等待60秒，配置会自动生效，无需重启应用。

## 如何扩展自定义日志路由
只需两步即可添加新的独立日志配置：

1. **新增Appender定义**
```xml
<appender name="XXX" class="ch.qos.logback.core.rolling.RollingFileAppender">
    <file>${LOG_PATH}/xxx.log</file>
    <rollingPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy">
        <FileNamePattern>${LOG_PATH}/xxx.%d{yyyy-MM-dd}.%i.log.gz</FileNamePattern>
        <maxFileSize>100MB</maxFileSize>
        <maxHistory>30</maxHistory>
        <totalSizeCap>10GB</totalSizeCap>
    </rollingPolicy>
    <encoder>
        <pattern>${LOG_PATTERN}</pattern>
        <charset>${CHARSET}</charset>
    </encoder>
</appender>
```

2. **新增Logger配置**
```xml
<!-- 包级别配置 -->
<logger name="com.example.log.xxxpackage" level="INFO" additivity="false">
    <appender-ref ref="XXX"/>
    <appender-ref ref="CONSOLE"/> <!-- 可选：同时输出到控制台 -->
</logger>

<!-- 类级别配置 -->
<logger name="com.example.log.service.XxxService" level="DEBUG" additivity="false">
    <appender-ref ref="XXX"/>
</logger>
```

> 注意：`additivity="false"` 配置非常重要，它可以避免日志重复输出到父级Appender。

## 核心配置说明
| 配置项 | 说明 |
|-------|------|
| `scan="true" scanPeriod="60 seconds"` | 开启配置热更新，每60秒自动检查配置文件变化 |
| `SizeAndTimeBasedRollingPolicy` | 按时间和文件大小双重滚动策略 |
| `maxFileSize="100MB"` | 单个日志文件最大100MB，超过自动分割 |
| `maxHistory="30"` | 保留30天的历史日志 |
| `totalSizeCap="10GB"` | 总日志大小不超过10GB，超过自动删除最旧的日志 |
| `additivity="false"` | 禁止日志向上传递到父Logger，避免重复输出 |
