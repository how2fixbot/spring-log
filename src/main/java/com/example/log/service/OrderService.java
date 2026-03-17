package com.example.log.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

/**
 * 订单服务类，演示SiftingAppender动态日志使用
 */
@Service
public class OrderService {

    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

    public void createOrder() {
        // 设置模块名为order，日志自动输出到order.log
        MDC.put("module", "order");
        try {
            logger.info("开始创建订单");
            logger.debug("订单参数校验通过");
            logger.info("订单创建成功，订单号：{}", System.currentTimeMillis());
        } finally {
            // 清除MDC，避免影响其他线程
            MDC.remove("module");
        }
    }

    public void payOrder() {
        // 设置模块名为payment，日志自动输出到payment.log
        MDC.put("module", "payment");
        try {
            logger.info("开始支付订单");
            logger.info("调用支付接口成功");
            logger.warn("支付金额大于1000元，触发风控校验");
        } finally {
            MDC.remove("module");
        }
    }
}
