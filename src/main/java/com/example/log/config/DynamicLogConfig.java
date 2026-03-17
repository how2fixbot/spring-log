package com.example.log.config;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.encoder.PatternLayoutEncoder;
import ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy;
import ch.qos.logback.core.rolling.RollingFileAppender;
import ch.qos.logback.core.util.FileSize;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 动态日志配置类：从application.yml读取配置，自动生成日志Appender
 */
@Configuration
@ConfigurationProperties(prefix = "log")
public class DynamicLogConfig implements InitializingBean {

    private static final org.slf4j.Logger logger = LoggerFactory.getLogger(DynamicLogConfig.class);

    /**
     * 日志模块配置列表，从application.yml读取
     */
    private List<LogModule> modules;

    private String logPath = "./logs";
    private String logPattern = "%d{yyyy-MM-dd HH:mm:ss.SSS} [%thread] %-5level %logger{50} - %msg%n";
    private int maxHistory = 30;
    private String maxFileSize = "100MB";
    private String totalSizeCap = "10GB";

    @Override
    public void afterPropertiesSet() {
        LoggerContext context = (LoggerContext) LoggerFactory.getILoggerFactory();

        // 获取控制台Appender（已经在默认配置中存在）
        Logger rootLogger = context.getLogger(Logger.ROOT_LOGGER_NAME);

        // 为每个模块动态创建Appender和Logger
        for (LogModule module : modules) {
            createModuleAppender(context, module);
            logger.info("动态日志模块[{}]配置完成，日志输出到：{}/{}.log",
                module.getName(), logPath, module.getName());
        }
    }

    /**
     * 为单个模块创建Appender和Logger
     */
    private void createModuleAppender(LoggerContext context, LogModule module) {
        // 1. 创建RollingFileAppender
        RollingFileAppender appender = new RollingFileAppender();
        appender.setContext(context);
        appender.setName(module.getName().toUpperCase() + "_FILE");
        appender.setFile(logPath + "/" + module.getName() + ".log");

        // 2. 设置滚动策略
        SizeAndTimeBasedRollingPolicy rollingPolicy = new SizeAndTimeBasedRollingPolicy();
        rollingPolicy.setContext(context);
        rollingPolicy.setParent(appender);
        rollingPolicy.setFileNamePattern(logPath + "/" + module.getName() + ".%d{yyyy-MM-dd}.%i.log.gz");
        rollingPolicy.setMaxHistory(maxHistory);
        rollingPolicy.setMaxFileSize(FileSize.valueOf(maxFileSize));
        rollingPolicy.setTotalSizeCap(FileSize.valueOf(totalSizeCap));
        rollingPolicy.start();

        // 3. 设置编码器
        PatternLayoutEncoder encoder = new PatternLayoutEncoder();
        encoder.setContext(context);
        encoder.setPattern(logPattern);
        encoder.setCharset(StandardCharsets.UTF_8);
        encoder.start();

        // 4. 组装Appender
        appender.setRollingPolicy(rollingPolicy);
        appender.setEncoder(encoder);
        appender.start();

        // 5. 创建Logger并关联Appender
        Logger logger = context.getLogger(module.getPackageName());
        logger.setLevel(Level.toLevel(module.getLevel()));
        logger.setAdditive(false); // 避免重复输出
        logger.addAppender(appender);

        // 可选：同时输出到控制台
        Logger rootLogger = context.getLogger(Logger.ROOT_LOGGER_NAME);
        rootLogger.iteratorForAppenders().forEachRemaining(rootAppender -> {
            if ("CONSOLE".equals(rootAppender.getName())) {
                logger.addAppender(rootAppender);
            }
        });
    }

    // Getters and Setters
    public List<LogModule> getModules() {
        return modules;
    }

    public void setModules(List<LogModule> modules) {
        this.modules = modules;
    }

    public String getLogPath() {
        return logPath;
    }

    public void setLogPath(String logPath) {
        this.logPath = logPath;
    }

    public String getLogPattern() {
        return logPattern;
    }

    public void setLogPattern(String logPattern) {
        this.logPattern = logPattern;
    }

    public int getMaxHistory() {
        return maxHistory;
    }

    public void setMaxHistory(int maxHistory) {
        this.maxHistory = maxHistory;
    }

    public String getMaxFileSize() {
        return maxFileSize;
    }

    public void setMaxFileSize(String maxFileSize) {
        this.maxFileSize = maxFileSize;
    }

    public String getTotalSizeCap() {
        return totalSizeCap;
    }

    public void setTotalSizeCap(String totalSizeCap) {
        this.totalSizeCap = totalSizeCap;
    }

    /**
     * 日志模块配置
     */
    public static class LogModule {
        /**
         * 模块名称（日志文件名）
         */
        private String name;
        /**
         * 要拦截的包名
         */
        private String packageName;
        /**
         * 日志级别
         */
        private String level = "INFO";

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getPackageName() {
            return packageName;
        }

        public void setPackageName(String packageName) {
            this.packageName = packageName;
        }

        public String getLevel() {
            return level;
        }

        public void setLevel(String level) {
            this.level = level;
        }
    }
}
