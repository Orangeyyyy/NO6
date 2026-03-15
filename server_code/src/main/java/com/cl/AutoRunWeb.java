package com.cl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;
import java.io.IOException;
import java.net.URI;

@Configuration
public class AutoRunWeb {
    private static final Logger logger = LoggerFactory.getLogger(AutoRunWeb.class);
    
    // 这里是注入你 yml 配置的端口号
    @Value("${server.port}")
    private String appPort;
    
    // 是否自动打开浏览器（默认 false，只在本地开发时开启）
    @Value("${auto.open.browser:false}")
    private boolean autoOpenBrowser;

    /**
     * 监听事件（当项目启动后），启动浏览器
     */
    @EventListener({ApplicationReadyEvent.class})
    void applicationReadyEvent() {
        // 如果未启用自动打开浏览器，则跳过
        if (!autoOpenBrowser) {
            logger.info("应用已启动，自动打开浏览器功能已禁用");
            return;
        }
        
        logger.info("应用已经准备就绪，正在启动浏览器...");
        
        // 需要启动的 url（appPort 是端口号）
        String url1 = "http://localhost:" + appPort + "/" + "cl515882190/client/index.html";
        String url2 = "http://localhost:" + appPort + "/" + "cl515882190/manage/index.html#/login";
        
        // 使用跨平台的方式打开浏览器
        if (Desktop.isDesktopSupported()) {
            Desktop desktop = Desktop.getDesktop();
            try {
                desktop.browse(new URI(url1));
                Thread.sleep(1000); // 等待 1 秒再打开第二个
                desktop.browse(new URI(url2));
                logger.info("浏览器已启动，访问地址：{} 和 {}", url1, url2);
            } catch (Exception e) {
                logger.warn("打开浏览器失败：{}", e.getMessage());
            }
        } else {
            logger.warn("当前环境不支持自动打开浏览器");
        }
    }
}