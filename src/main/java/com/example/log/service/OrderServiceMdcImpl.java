package com.example.log.service;

import com.example.log.enums.LogModuleEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

/**
 * MDC方式实现的订单服务
 * 原有方式保留，单独实现，不与其他方式混合
 */
@Service
public class OrderServiceMdcImpl {

    private static final Logger logger = LoggerFactory.getLogger(OrderServiceMdcImpl.class);

    /**
     * 创建订单 - MDC方式
     */
    public void createOrder() {
        // 设置模块名为order，日志自动输出到order.log
        MDC.put("module", LogModuleEnum.ORDER.getName());
        try {
            logger.info("开始创建订单");
            logger.debug("订单参数校验通过");
            logger.info("订单创建成功，订单号：{}", System.currentTimeMillis());
        } finally {
            // 清除MDC，避免影响其他线程
            MDC.remove("module");
        }
    }

    /**
     * 支付订单 - MDC方式
     */
    public void payOrder() {
        // 设置模块名为payment，日志自动输出到payment.log
        MDC.put("module", LogModuleEnum.PAYMENT.getName());
        try {
            logger.info("开始支付订单");
            logger.info("调用支付接口成功");
            logger.warn("支付金额大于1000元，触发风控校验");
        } finally {
            MDC.remove("module");
        }
    }
}
