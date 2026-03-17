package com.example.log.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * 用户服务类，用于验证服务层日志和特定类日志输出
 */
@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    public void testLog() {
        logger.debug("这是UserService的DEBUG日志");
        logger.info("这是UserService的INFO日志");
        logger.warn("这是UserService的WARN日志");
        logger.error("这是UserService的ERROR日志");
    }

    public void getUserInfo() {
        logger.info("获取用户信息业务逻辑执行");
        // 模拟业务逻辑
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            logger.error("线程中断异常", e);
        }
        logger.info("用户信息获取完成");
    }
}
