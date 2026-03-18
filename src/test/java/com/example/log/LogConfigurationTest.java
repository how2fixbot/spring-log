package com.example.log;

import com.example.log.controller.TestController;
import com.example.log.service.UserService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import static org.junit.Assert.*;

/**
 * 日志配置测试类，验证日志是否正确输出到对应文件
 */
@RunWith(SpringRunner.class)
@SpringBootTest
public class LogConfigurationTest {

    private static final Logger logger = LoggerFactory.getLogger(LogConfigurationTest.class);

    @Autowired
    private TestController testController;

    @Autowired
    private UserService userService;

    @Test
    void testLogOutput() throws IOException {
        // 先清理历史日志文件
        cleanLogFiles();

        // 打印测试日志
        logger.info("这是根日志输出测试");

        // 调用Controller方法，触发Controller日志
        String result = testController.testLog();
        assertEquals("日志测试完成", result);

        // 调用Service方法，触发Service日志
        userService.getUserInfo();

        // 等待日志写入
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // 验证日志文件是否生成
        File logDir = new File("./logs");
        assertTrue(logDir.exists(), "日志目录不存在");

        File controllerLog = new File("./logs/controller.log");
        assertTrue(controllerLog.exists(), "controller.log文件不存在");

        File serviceLog = new File("./logs/service.log");
        assertTrue(serviceLog.exists(), "service.log文件不存在");

        File specialClassLog = new File("./logs/special-class.log");
        assertTrue(specialClassLog.exists(), "special-class.log文件不存在");

        File rootLog = new File("./logs/root.log");
        assertTrue(rootLog.exists(), "root.log文件不存在");

        // 验证日志内容是否正确
        List<String> controllerContent = Files.readAllLines(controllerLog.toPath());
        assertTrue(controllerContent.stream().anyMatch(line -> line.contains("这是Controller层的INFO日志")),
                "controller.log中未找到Controller层日志");
        assertFalse(controllerContent.stream().anyMatch(line -> line.contains("这是UserService的INFO日志")),
                "controller.log中不应该包含Service层日志");

        List<String> specialClassContent = Files.readAllLines(specialClassLog.toPath());
        assertTrue(specialClassContent.stream().anyMatch(line -> line.contains("这是UserService的INFO日志")),
                "special-class.log中未找到UserService日志");

        List<String> rootContent = Files.readAllLines(rootLog.toPath());
        assertTrue(rootContent.stream().anyMatch(line -> line.contains("这是根日志输出测试")),
                "root.log中未找到根日志");

        System.out.println("日志配置测试通过！");
        System.out.println("日志文件已生成在: " + logDir.getAbsolutePath());
        System.out.println("- controller.log: 包含所有Controller层日志");
        System.out.println("- service.log: 包含所有Service层日志（除了UserService）");
        System.out.println("- special-class.log: 包含UserService类的所有日志");
        System.out.println("- root.log: 包含所有其他未单独配置的日志");
    }

    private void cleanLogFiles() {
        File logDir = new File("./logs");
        if (logDir.exists() && logDir.isDirectory()) {
            File[] files = logDir.listFiles((dir, name) -> name.endsWith(".log") || name.endsWith(".log.gz"));
            if (files != null) {
                for (File file : files) {
                    file.delete();
                }
            }
        }
    }
}
