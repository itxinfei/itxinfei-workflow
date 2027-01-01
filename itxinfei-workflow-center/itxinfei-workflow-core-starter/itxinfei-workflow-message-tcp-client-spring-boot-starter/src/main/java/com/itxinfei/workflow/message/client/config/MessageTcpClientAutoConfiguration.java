package com.itxinfei.workflow.message.client.config;

import com.itxinfei.workflow.cmd.properties.MessageReceiverAsyncExecutorProperties;
import com.itxinfei.workflow.message.client.client.WorkflowNettyClient;
import com.itxinfei.workflow.message.client.perporties.MessageTcpClientProperties;
import com.itxinfei.workflow.message.client.perporties.MessageTcpSenderProperties;
import com.itxinfei.workflow.message.client.sender.MessageTcpSender;
import com.itxinfei.workflow.message.client.server.handler.WorkflowClientHeartbeatHandler;
import com.itxinfei.workflow.message.client.server.handler.WorkflowClientInitializer;
import com.itxinfei.workflow.message.client.server.handler.WorkflowClientMessageHandler;
import com.itxinfei.workflow.message.client.service.TcpAuthService;
import com.itxinfei.workflow.message.client.service.TcpSenderService;
import com.itxinfei.workflow.message.client.service.impl.TcpAuthServiceImpl;
import com.itxinfei.workflow.message.client.service.impl.TcpSenderServiceImpl;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.concurrent.CustomizableThreadFactory;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/*
 * @author itxinfei（心飞为你飞）
 * @description 在发送器启动后，自动转配http发送器
 * @date 2023/5/13 15:40
 * @version 1.0
 **/
@AutoConfigureBefore(name = "com.itxinfei.workflow.message.sender.config.MessageSenderAutoConfiguration")
@EnableConfigurationProperties({MessageTcpSenderProperties.class, MessageTcpClientProperties.class})
public class MessageTcpClientAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public MessageTcpSender messageTcpSender() {
        return new MessageTcpSender();
    }

    @Bean
    @ConditionalOnMissingBean
    public WorkflowClientInitializer itxinfeiClientInitializer() {
        return new WorkflowClientInitializer();
    }

    @Bean
    @ConditionalOnMissingBean
    public TcpAuthService tcpAuthService() {
        return new TcpAuthServiceImpl();
    }

    @Bean
    @ConditionalOnMissingBean
    public TcpSenderService tcpSenderService() {
        return new TcpSenderServiceImpl();
    }


    @Bean
    @ConditionalOnMissingBean
    public WorkflowClientHeartbeatHandler itxinfeiClientHeartbeatHandler() {
        return new WorkflowClientHeartbeatHandler();
    }

    @Bean
    @ConditionalOnMissingBean
    public WorkflowNettyClient itxinfeiNettyClient() {
        return new WorkflowNettyClient();
    }

    @Bean
    @ConditionalOnMissingBean
    public WorkflowClientMessageHandler itxinfeiClientMessageHandler() {
        return new WorkflowClientMessageHandler();
    }

    @Bean
    @ConditionalOnMissingBean(name="itxinfeiMessageReceiverAsyncExecutor")
    public ExecutorService itxinfeiMessageReceiverAsyncExecutor(MessageReceiverAsyncExecutorProperties properties) {
        CustomizableThreadFactory threadFactory = new CustomizableThreadFactory(properties.getThreadNamePrefix()+"client-");
        return new ThreadPoolExecutor(properties.getCorePoolSize(),
                properties.getMaxPoolSize(), properties.getKeepAliveTime(),
                TimeUnit.MILLISECONDS,
                new ArrayBlockingQueue<Runnable>(properties.getQueueSize()),
                threadFactory,
                new ThreadPoolExecutor.CallerRunsPolicy());
    }

}
