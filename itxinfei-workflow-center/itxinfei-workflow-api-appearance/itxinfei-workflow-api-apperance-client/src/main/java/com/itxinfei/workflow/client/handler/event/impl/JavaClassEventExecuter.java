package com.itxinfei.workflow.client.handler.event.impl;

import com.itxinfei.workflow.api.client.WorkflowProcessConstants;
import com.itxinfei.workflow.client.exception.BpmnException;
import com.itxinfei.workflow.client.handler.event.WorkflowEventExecuter;
import com.itxinfei.workflow.client.handler.event.extension.ActivitiClassListener;
import com.itxinfei.workflow.common.enums.EventOperationTypeEnum;
import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.Map;

/*
 * @author itxinfei（心飞为你飞）
 * @description 执行Java类
 * @date 2023/5/26 15:20
 * @version 1.0
 **/
@Component
@Slf4j
public class JavaClassEventExecuter implements WorkflowEventExecuter {
    @Autowired
    ApplicationContext applicationContext;

    @Override
    public EventOperationTypeEnum getType() {
        return EventOperationTypeEnum.EXECUTE_CLASS;
    }

    @Override
    public void executer(WorkflowActivitiEvent itxinfeiActivitiEvent, Message message, MessageContext messageContext) {
        // className 如果是#开头，则为bean
        String className = itxinfeiActivitiEvent.getTargetName();
        try {
            Class<?> aClass = null;
            Object instance = null;
            if(className.startsWith("#")){
                instance = applicationContext.getBean(className.substring(1));
                if(instance!=null){
                    aClass = instance.getClass();
                }
            }else{
                aClass = Class.forName(className);
                instance = aClass.getDeclaredConstructor().newInstance();
            }
            if(aClass!=null&&instance!=null){
               if(instance instanceof ActivitiClassListener){

                   ActivitiClassListener javaClassListenner = (ActivitiClassListener)instance;
                   Map<String, String> variable = javaClassListenner.onEvent(itxinfeiActivitiEvent);
                   messageContext.addResult(EventOperationTypeEnum.EXECUTE_CLASS.name(),variable);

               }else{
                   messageContext.addError(EventOperationTypeEnum.EXECUTE_CLASS.name(),"对应的"+className+"类没有实现JavaClassListenner接口");
                   log.error("对应的{}类没有实现JavaClassListenner接口",className);
               }
            }else{
                messageContext.addError(EventOperationTypeEnum.EXECUTE_CLASS.name(),"未来找到对应的执行类："+className);
                log.error("未来找到对应的执行类：{}",className);
            }
        } catch (BpmnException e) {
            messageContext.addError(WorkflowProcessConstants.BPMN_ERROR,e.getErrorCode());
            messageContext.addError(EventOperationTypeEnum.EXECUTE_CLASS.name(),"执行Java Class/Bean【"+className+"】 时出错："+e.getMessage());
            log.error("抛出bpmn错误代码：{}",className);
        }  catch (ClassNotFoundException e) {
            messageContext.addError(EventOperationTypeEnum.EXECUTE_CLASS.name(),"未来找到对应的执行类："+className);
            log.error("未来找到对应的执行类：{}",className);
        } catch (Exception e) {
            messageContext.addError(EventOperationTypeEnum.EXECUTE_CLASS.name(),"执行Java Class/Bean【"+className+"】 时出错："+e.getMessage());
            log.error("执行Java Class/Bean【{}】 时出错：{}",className,e);
        }
    }

}
