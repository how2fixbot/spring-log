package com.example.log.enums;

/**
 * 日志模块枚举，与logback配置文件中的配置一一对应
 * 避免硬编码字符串，统一管理所有日志模块
 */
public enum LogModuleEnum {

    /**
     * 控制器层日志模块
     * 对应xml配置：CONTROLLER_FILE appender
     */
    CONTROLLER("controller", "com.example.log.controller", "DEBUG"),

    /**
     * 服务层日志模块
     * 对应xml配置：SERVICE_FILE appender
     */
    SERVICE("service", "com.example.log.service", "INFO"),

    /**
     * 特定类日志模块（UserService）
     * 对应xml配置：SPECIAL_CLASS_FILE appender
     */
    SPECIAL_CLASS("special-class", "com.example.log.service.UserService", "DEBUG"),

    /**
     * 订单模块
     * 对应动态配置中的order模块
     */
    ORDER("order", "com.example.log.order", "INFO"),

    /**
     * 支付模块
     * 对应动态配置中的payment模块
     */
    PAYMENT("payment", "com.example.log.payment", "INFO"),

    /**
     * 用户模块
     * 对应动态配置中的user模块
     */
    USER("user", "com.example.log.user", "WARN"),

    /**
     * 根日志模块
     * 对应xml配置：ROOT_FILE appender
     */
    ROOT("root", "root", "INFO");

    /**
     * 模块名称（对应日志文件名）
     */
    private final String name;

    /**
     * 模块对应的包名/类名
     */
    private final String packageName;

    /**
     * 默认日志级别
     */
    private final String defaultLevel;

    LogModuleEnum(String name, String packageName, String defaultLevel) {
        this.name = name;
        this.packageName = packageName;
        this.defaultLevel = defaultLevel;
    }

    public String getName() {
        return name;
    }

    public String getPackageName() {
        return packageName;
    }

    public String getDefaultLevel() {
        return defaultLevel;
    }

    /**
     * 根据模块名称获取枚举
     * @param name 模块名称
     * @return 对应的枚举，找不到返回null
     */
    public static LogModuleEnum getByName(String name) {
        for (LogModuleEnum module : values()) {
            if (module.getName().equals(name)) {
                return module;
            }
        }
        return null;
    }

    /**
     * 根据包名获取枚举
     * @param packageName 包名/类名
     * @return 对应的枚举，找不到返回null
     */
    public static LogModuleEnum getByPackageName(String packageName) {
        for (LogModuleEnum module : values()) {
            if (module.getPackageName().equals(packageName)) {
                return module;
            }
        }
        return null;
    }
}
