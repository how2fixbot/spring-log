package com.example.log.service;

import com.example.log.enums.LogModuleEnum;
import com.example.log.utils.LogFactory;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

/**
 * 主动获取Logger方式实现的订单服务
 * 新增方式单独实现，不与MDC方式混合
 */
@Service
public class OrderServiceDirectImpl {

    /**
     * 订单模块日志：直接通过枚举获取，无需MDC
     */
    private static final Logger orderLogger = LogFactory.getLogger(LogModuleEnum.ORDER, OrderServiceDirectImpl.class);

    /**
     * 支付模块日志：直接通过枚举获取，无需MDC
     */
    private static final Logger paymentLogger = LogFactory.getLogger(LogModuleEnum.PAYMENT, OrderServiceDirectImpl.class);

    /**
     * 创建订单 - 主动获取Logger方式
     */
    public void createOrder() {
        // 无需设置MDC，日志自动输出到order.log
        orderLogger.info("开始创建订单");
        orderLogger.debug("订单参数校验通过");
        orderLogger.info("订单创建成功，订单号：{}", System.currentTimeMillis());
    }

    /**
     * 支付订单 - 主动获取Logger方式
     */
    public void payOrder() {
        // 无需设置MDC，日志自动输出到payment.log
        paymentLogger.info("开始支付订单");
        paymentLogger.info("调用支付接口成功");
        paymentLogger.warn("支付金额大于1000元，触发风控校验");
    }
}
