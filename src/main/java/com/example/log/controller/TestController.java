package com.example.log.controller;

import com.example.log.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 测试控制器，用于验证控制器层日志输出
 */
@RestController
@RequestMapping("/test")
public class TestController {

    private static final Logger logger = LoggerFactory.getLogger(TestController.class);

    @Autowired
    private UserService userService;

    @GetMapping("/log")
    public String testLog() {
        logger.debug("这是Controller层的DEBUG日志");
        logger.info("这是Controller层的INFO日志");
        logger.warn("这是Controller层的WARN日志");
        logger.error("这是Controller层的ERROR日志");

        // 调用服务层方法，验证服务层日志
        userService.testLog();

        return "日志测试完成";
    }
}
