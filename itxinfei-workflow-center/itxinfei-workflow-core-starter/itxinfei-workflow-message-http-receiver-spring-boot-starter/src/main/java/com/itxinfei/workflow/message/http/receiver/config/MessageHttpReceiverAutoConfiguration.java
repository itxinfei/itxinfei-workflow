package com.itxinfei.workflow.message.http.receiver.config;

import com.itxinfei.workflow.message.http.receiver.controller.MessageHttpReceiverController;
import com.itxinfei.workflow.message.http.receiver.controller.PingController;
import com.itxinfei.workflow.message.http.receiver.properties.MessageHttpReceiverProperties;
import com.itxinfei.workflow.message.http.receiver.properties.MessageHttpSenderProperties;
import com.itxinfei.workflow.message.http.receiver.sender.ServerHttpSender;
import com.itxinfei.workflow.message.http.receiver.sender.service.HttpAuthService;
import com.itxinfei.workflow.message.http.receiver.sender.service.impl.HttpAuthServiceImpl;
import com.itxinfei.workflow.message.http.receiver.service.HttpAuthCheckService;
import com.itxinfei.workflow.message.http.receiver.service.HttpReceiverService;
import com.itxinfei.workflow.message.http.receiver.service.impl.HttpAuthCheckServiceImpl;
import com.itxinfei.workflow.message.http.receiver.service.impl.HttpReceiverServiceImpl;
import com.itxinfei.workflow.message.sender.Sender;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/*
 * @author itxinfei（心飞为你飞）
 * @description 在发送器启动后，自动转配http发送器
 * @date 2023/5/13 15:40
 * @version 1.0
 **/
@AutoConfigureAfter(name = "com.itxinfei.workflow.message.sender.config.MessageSenderAutoConfiguration")
@EnableConfigurationProperties(MessageHttpReceiverProperties.class)
public class MessageHttpReceiverAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public HttpAuthCheckService httpAuthCheckService() {
        return new HttpAuthCheckServiceImpl();
    }

    @Bean
    @ConditionalOnMissingBean
    public HttpReceiverService httpReceiverService() {
        return new HttpReceiverServiceImpl();
    }


    /**
     * 内置controller加载
     *
     * @return
     */
    @Bean
    @ConditionalOnMissingBean
    public MessageHttpReceiverController initMessageHttpReceiverController() {
        return new MessageHttpReceiverController();
    }


    @Bean("itxinfeiServerHttpAuthServiceInit")
    @ConditionalOnMissingBean
    public HttpAuthService itxinfeiServerHttpAuthServiceInit() {
        return new HttpAuthServiceImpl();
    }

    @Bean("itxinfeiServerMessageHttpSenderPropertiesInit")
    @ConditionalOnMissingBean
    public MessageHttpSenderProperties itxinfeiServerMessageHttpSenderPropertiesInit() {
        return new MessageHttpSenderProperties();
    }

    @Bean
    @ConditionalOnMissingBean
    public PingController initPingController() {
        return new PingController();
    }

    @Bean("itxinfeiMessageHttpSenderInit")
    @ConditionalOnMissingBean
    public Sender serverSender() {
        return new ServerHttpSender();
    }
}
