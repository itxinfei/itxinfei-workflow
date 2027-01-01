package com.itxinfei.workflow.message.sender.config;

import com.itxinfei.workflow.message.sender.MessageSenderExecuter;
import com.itxinfei.workflow.message.sender.MessageSenderManager;
import com.itxinfei.workflow.message.sender.impl.DefaultMessageSenderExecuterImpl;
import com.itxinfei.workflow.message.sender.properties.MessageSenderAsyncExecutorProperties;
import com.itxinfei.workflow.message.sender.properties.MessageSenderProperties;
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
 * @description 消息发送者自动化配置类
 * @date 2023/5/12 23:52
 * @version 1.0
 **/
@EnableConfigurationProperties({MessageSenderProperties.class, MessageSenderAsyncExecutorProperties.class})
public class MessageSenderAutoConfiguration {


    /**
     * 自定义一个异步线程池，用于执行异步发送的消息任务
     *
     * @param properties
     * @return
     */
    @Bean
    @ConditionalOnMissingBean(name = "messageSenderAsyncExecutor")
    public ExecutorService messageSenderAsyncExecutor(MessageSenderAsyncExecutorProperties properties) {
        CustomizableThreadFactory threadFactory = new CustomizableThreadFactory(properties.getThreadNamePrefix());
        return new ThreadPoolExecutor(properties.getCorePoolSize(),
                properties.getMaxPoolSize(), properties.getKeepAliveTime(),
                TimeUnit.MILLISECONDS,
                new ArrayBlockingQueue<Runnable>(properties.getQueueSize()),
                threadFactory,
                new ThreadPoolExecutor.CallerRunsPolicy());
    }

    @Bean
    @ConditionalOnMissingBean
    public MessageSenderManager messageSenderManager() {
        return new MessageSenderManager();
    }


    @Bean
    @ConditionalOnMissingBean
    public MessageSenderExecuter messageSenderExecuter() {
        return new DefaultMessageSenderExecuterImpl();
    }


}
