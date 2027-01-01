package com.itxinfei.workflow.server.config;

import com.itxinfei.workflow.server.template.WorkflowServerApperanceTemplate;
import com.itxinfei.workflow.server.template.impl.WorkflowServerApperanceTemplateImpl;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/*
 * @author itxinfei（心飞为你飞）
 * @description 服务端的外观自动转配类
 * @date 2023/5/24 19:44
 * @version 1.0
 **/
@Configuration
@AutoConfigureAfter(name = "com.itxinfei.workflow.message.sender.config.MessageSenderAutoConfiguration")
public class WorkflowServerApperanceAutoConfiguration {

    /**
     * 自动配置暴露的客户端API
     */
    @Bean("itxinfeiServerApperanceTemplate")
    @ConditionalOnMissingBean
    public WorkflowServerApperanceTemplate itxinfeiServerApperanceTemplate() {
        return new WorkflowServerApperanceTemplateImpl();
    }

}
