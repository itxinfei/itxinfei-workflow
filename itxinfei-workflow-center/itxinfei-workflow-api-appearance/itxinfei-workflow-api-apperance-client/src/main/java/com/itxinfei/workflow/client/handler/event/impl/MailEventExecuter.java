package com.itxinfei.workflow.client.handler.event.impl;

import com.itxinfei.workflow.client.handler.event.WorkflowEventExecuter;
import com.itxinfei.workflow.client.handler.event.extension.ActivitiMailListener;
import com.itxinfei.workflow.common.enums.EventOperationTypeEnum;
import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
 * @author itxinfei（心飞为你飞）
 * @description 回调发邮件
 * @date 2023/5/26 15:20
 * @version 1.0
 **/
@Component
@Slf4j
public class MailEventExecuter implements WorkflowEventExecuter, ApplicationContextAware {
    @Autowired
    ApplicationContext applicationContext;

    static Set<ActivitiMailListener> MAIL_LISTENER = new HashSet<>();

    @Override
    public EventOperationTypeEnum getType() {
        return EventOperationTypeEnum.SEND_MAIL_EVENT_NOTICE;
    }

    @Override
    public void executer(WorkflowActivitiEvent itxinfeiActivitiEvent, Message message, MessageContext messageContext) {
        String signalName = itxinfeiActivitiEvent.getTargetName();
        if(MAIL_LISTENER.size()==0){
            log.error("有任务调用了客户端的邮件发送功能，请提供相关ActivitiMailListener接口的实现~");
        }
        for (ActivitiMailListener activitiMailListener : MAIL_LISTENER) {
            try{
                activitiMailListener.onMail(itxinfeiActivitiEvent);
            }catch (Exception e){
                messageContext.addError(EventOperationTypeEnum.SIGNAL_EVENT_NOTICE.name(),"执行MAIL【"+signalName+"】 时出错："+e.getMessage());
                log.error("执行MAIL【{}】 时出错：{}",signalName,e);
            }
        }
    }

    /**
     * @param applicationContext
     * @throws BeansException
     */
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        Map<String, ActivitiMailListener> beans = applicationContext.getBeansOfType(ActivitiMailListener.class);
        MAIL_LISTENER.addAll(beans.values());
    }
}
