package com.example.log.utils;

import com.example.log.enums.LogModuleEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 日志工厂工具类，通过枚举模块获取对应的Logger
 * 直接通过模块枚举获取Logger，无需手动设置MDC，日志自动输出到对应模块文件
 */
public class LogFactory {

    /**
     * 根据模块枚举获取Logger
     * @param module 日志模块枚举
     * @return 对应模块的Logger
     */
    public static Logger getLogger(LogModuleEnum module) {
        // 以模块名称作为Logger名称，与logback配置中的logger name对应
        return LoggerFactory.getLogger(module.getName());
    }

    /**
     * 根据模块枚举和类获取Logger（包含类信息，方便定位）
     * @param module 日志模块枚举
     * @param clazz 所在类
     * @return 对应模块的Logger
     */
    public static Logger getLogger(LogModuleEnum module, Class<?> clazz) {
        // 格式：模块名.类名，既可以匹配logback的模块配置，又能保留类信息
        return LoggerFactory.getLogger(module.getName() + "." + clazz.getSimpleName());
    }

    /**
     * 根据模块名称获取Logger
     * @param moduleName 模块名称
     * @return 对应模块的Logger
     */
    public static Logger getLogger(String moduleName) {
        return LoggerFactory.getLogger(moduleName);
    }
}
