package com.itxinfei.workflow.client.config;

import com.itxinfei.workflow.client.manager.WorkflowSubmitHandlerManager;
import com.itxinfei.workflow.client.manager.WorkflowVariableHandlerManager;
import com.itxinfei.workflow.client.scan.WorkflowVariableHandlerScan;
import com.itxinfei.workflow.client.submit.items.VaribaleMessage;
import com.itxinfei.workflow.client.template.WorkflowClientApperanceTemplate;
import com.itxinfei.workflow.client.template.impl.DefaultWorkflowClientApperanceTemplate;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * 客户端的外观类
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 发送消息的自动配置类
 * @date: 2022/12/28 10:10
 */
@Configuration
@AutoConfigureAfter(name = "com.itxinfei.workflow.message.sender.config.MessageSenderAutoConfiguration")
@ComponentScan(value={"com.itxinfei.workflow.client.handler","com.itxinfei.workflow.client.handler.sys.methods"})
public class WorkflowClientApperanceAutoConfiguration {

    /**
     * 自动配置暴露的客户端API
     */
    @Bean
    @ConditionalOnMissingBean
    public WorkflowClientApperanceTemplate itxinfeiClientApperanceTemplate() {
        return new DefaultWorkflowClientApperanceTemplate();
    }

    @Bean
    @ConditionalOnMissingBean
    public WorkflowVariableHandlerScan itxinfeiSpelHandlerScan() {
        return new WorkflowVariableHandlerScan();
    }

    /**
     * 变量管理器
     * @return
     */
    @Bean
    @ConditionalOnMissingBean
    public WorkflowVariableHandlerManager itxinfeiSpelHandlerManager() {
        return new WorkflowVariableHandlerManager();
    }

    /**
     * 上报管理器
     * @return
     */
    @Bean
    @ConditionalOnMissingBean
    public WorkflowSubmitHandlerManager submitHandlerManager(){
        return new WorkflowSubmitHandlerManager();
    }

    @Bean
    @ConditionalOnMissingBean
    public VaribaleMessage varibaleMessage(){
        return new VaribaleMessage();
    }
}
