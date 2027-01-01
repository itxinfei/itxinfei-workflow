package com.itxinfei.workflow.client.handler.event.impl;

import com.itxinfei.workflow.client.handler.event.extension.ActivitiErrorCodeListener;
import com.itxinfei.workflow.client.handler.event.WorkflowEventExecuter;
import com.itxinfei.workflow.common.dtos.Complex;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/*
 * @author itxinfei（心飞为你飞）
 * @description 回调信号
 * @date 2023/5/26 15:20
 * @version 1.0
 **/
@Component
@Slf4j
public class ErrorCodeEventExecuter implements WorkflowEventExecuter, ApplicationContextAware {
    @Autowired
    ApplicationContext applicationContext;

    static ConcurrentHashMap<String, List<Complex<String, ActivitiErrorCodeListener>>> ERROR_CODE_LISTENER = new ConcurrentHashMap<>();

    @Override
    public EventOperationTypeEnum getType() {
        return EventOperationTypeEnum.ERROR_CODE_EVENT_NOTICE;
    }

    @Override
    public void executer(WorkflowActivitiEvent itxinfeiActivitiEvent, Message message, MessageContext messageContext) {
        String signalName = itxinfeiActivitiEvent.getTargetName();
        List<Complex<String, ActivitiErrorCodeListener>> list = ERROR_CODE_LISTENER.get(signalName);
        if(list!=null){
            for (Complex<String, ActivitiErrorCodeListener> complex : list) {
                try{
                    complex.getSecond().onErrorCode(itxinfeiActivitiEvent);
                }catch (Exception e){
                    messageContext.addError(EventOperationTypeEnum.ERROR_CODE_EVENT_NOTICE.name(),"执行ErrorCode【"+signalName+"】 时出错："+e.getMessage());
                    log.error("执行ErrorCode【{}】 时出错：{}",signalName,e);
                }
            }
        }
    }

    /**
     * 扫描所有的信号监听器
     * @param applicationContext
     * @throws BeansException
     */
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        Map<String, ActivitiErrorCodeListener> beans = applicationContext.getBeansOfType(ActivitiErrorCodeListener.class);
        Map<String, List<Complex<String, ActivitiErrorCodeListener>>> collect = beans.values().stream().flatMap(lis -> {
            List<Complex<String, ActivitiErrorCodeListener>> temp = new ArrayList<>();
            for (String name : lis.errorCode()) {
                temp.add(new Complex<>(name, lis));
            }
            return temp.stream();
        }).collect(Collectors.groupingBy(Complex::getFirst));
        ERROR_CODE_LISTENER.putAll(collect);
    }
}
