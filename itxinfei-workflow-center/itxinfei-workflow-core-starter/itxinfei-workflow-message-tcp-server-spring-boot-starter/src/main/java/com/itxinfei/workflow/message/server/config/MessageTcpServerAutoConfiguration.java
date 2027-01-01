package com.itxinfei.workflow.message.server.config;

import com.itxinfei.workflow.cmd.properties.MessageReceiverAsyncExecutorProperties;
import com.itxinfei.workflow.message.server.message.MessageSessionFactory;
import com.itxinfei.workflow.message.server.perporties.MessageTcpReceiverProperties;
import com.itxinfei.workflow.message.server.perporties.MessageTcpServerProperties;
import com.itxinfei.workflow.message.server.sender.ServerTcpSender;
import com.itxinfei.workflow.message.server.server.WorkflowNettyServer;
import com.itxinfei.workflow.message.server.server.WorkflowServerInitializer;
import com.itxinfei.workflow.message.server.server.handler.WorkflowServerHeartbeatHandler;
import com.itxinfei.workflow.message.server.server.handler.WorkflowServerMessageHandler;
import com.itxinfei.workflow.message.server.service.TcpAuthCheckService;
import com.itxinfei.workflow.message.server.service.TcpReceiverService;
import com.itxinfei.workflow.message.server.service.impl.TcpAuthCheckServiceImpl;
import com.itxinfei.workflow.message.server.service.impl.TcpReceiverServiceImpl;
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
@AutoConfigureBefore(name="com.itxinfei.workflow.message.sender.config.MessageSenderAutoConfiguration")
@EnableConfigurationProperties({MessageTcpReceiverProperties.class, MessageTcpServerProperties.class})
public class MessageTcpServerAutoConfiguration {

    /**
     * 自定义一个异步线程池，用于执行异步发送的消息任务
     *
     * @param properties
     * @return
     */
    @Bean
    @ConditionalOnMissingBean(name="itxinfeiMessageReceiverAsyncExecutor")
    public ExecutorService itxinfeiMessageReceiverAsyncExecutor(MessageReceiverAsyncExecutorProperties properties) {
        CustomizableThreadFactory threadFactory = new CustomizableThreadFactory(properties.getThreadNamePrefix()+"server-");
        return new ThreadPoolExecutor(properties.getCorePoolSize(),
                properties.getMaxPoolSize(), properties.getKeepAliveTime(),
                TimeUnit.MILLISECONDS,
                new ArrayBlockingQueue<Runnable>(properties.getQueueSize()),
                threadFactory,
                new ThreadPoolExecutor.CallerRunsPolicy());
    }

    @Bean
    @ConditionalOnMissingBean(name="itxinfeiServerHeartbeatHandler")
    public WorkflowServerHeartbeatHandler itxinfeiServerHeartbeatHandler(){
        return new WorkflowServerHeartbeatHandler();
    }

    @Bean
    @ConditionalOnMissingBean(name="itxinfeiNettyServer")
    public WorkflowNettyServer itxinfeiNettyServer() {
        return new WorkflowNettyServer();
    }

    @Bean
    @ConditionalOnMissingBean
    public WorkflowServerInitializer itxinfeiServerInitializer() {
        return new WorkflowServerInitializer();
    }

    @Bean
    @ConditionalOnMissingBean
    public TcpAuthCheckService tcpAuthCheckService() {
        return new TcpAuthCheckServiceImpl();
    }

    @Bean
    @ConditionalOnMissingBean
    public TcpReceiverService tcpReceiverService() {
        return new TcpReceiverServiceImpl();
    }

    @Bean
    @ConditionalOnMissingBean
    public WorkflowServerMessageHandler itxinfeiServerMessageHandler() {
        return new WorkflowServerMessageHandler();
    }

    @Bean
    @ConditionalOnMissingBean(name="itxinfeiMessageSessionFactoryInit")
    public MessageSessionFactory itxinfeiMessageSessionFactoryInit() {
        return new MessageSessionFactory();
    }

    @Bean
    @ConditionalOnMissingBean(name="serverTcpSender")
    public ServerTcpSender serverTcpSender() {
        return new ServerTcpSender();
    }
}
