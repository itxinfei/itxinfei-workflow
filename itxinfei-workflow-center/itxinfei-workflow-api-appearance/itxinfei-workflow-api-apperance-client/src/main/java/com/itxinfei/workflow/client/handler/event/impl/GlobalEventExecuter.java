package com.itxinfei.workflow.client.handler.event.impl;

import com.itxinfei.workflow.client.handler.WorkflowAnnotationMethodManager;
import com.itxinfei.workflow.client.handler.event.WorkflowEventExecuter;
import com.itxinfei.workflow.client.handler.event.annotation.*;
import com.itxinfei.workflow.client.handler.event.extension.ActivitiEventListener;
import com.itxinfei.workflow.common.dtos.Complex;
import com.itxinfei.workflow.common.enums.EventOperationTypeEnum;
import com.itxinfei.workflow.common.enums.WorkflowActivitiEventTypeEnum;
import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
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
@DependsOn("itxinfeiAnnotationMethodManager")
@Slf4j
public class GlobalEventExecuter implements WorkflowEventExecuter, ApplicationListener<ContextRefreshedEvent> {
    @Autowired
    ApplicationContext applicationContext;

    static ConcurrentHashMap<WorkflowActivitiEventTypeEnum, List<Complex<WorkflowActivitiEventTypeEnum, ActivitiEventListener>>> GLOBAL_EVENT_LISTENER = new ConcurrentHashMap<>();

    @Override
    public EventOperationTypeEnum getType() {
        return EventOperationTypeEnum.GLOBAL_EVENT_NOTICE;
    }

    @Override
    public void executer(WorkflowActivitiEvent itxinfeiActivitiEvent, Message message, MessageContext messageContext) {
        String eventName = itxinfeiActivitiEvent.getEventName();
        List<Complex<WorkflowActivitiEventTypeEnum, ActivitiEventListener>> list = GLOBAL_EVENT_LISTENER.get(WorkflowActivitiEventTypeEnum.valueOf(eventName));
        if (list != null) {
            for (Complex<WorkflowActivitiEventTypeEnum, ActivitiEventListener> complex : list) {
                try {
                    complex.getSecond().onEvent(itxinfeiActivitiEvent);
                    messageContext.addResultAndCount("msg","通知成功");
                } catch (Exception e) {
                    messageContext.addError(EventOperationTypeEnum.GLOBAL_EVENT_NOTICE.name(), "执行GlobalEvent【" + eventName + "】 时出错：" + e.getMessage());
                    log.error("执行GlobalEvent【{}】 时出错：{}", eventName, e);
                }
            }
        }
    }

    /**
     * 扫描所有的信号监听器
     *
     * @throws BeansException
     */
    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        Map<String, ActivitiEventListener> beans = applicationContext.getBeansOfType(ActivitiEventListener.class);
        Map<WorkflowActivitiEventTypeEnum, List<Complex<WorkflowActivitiEventTypeEnum, ActivitiEventListener>>> collect = beans.values().stream().flatMap(lis -> {
            List<Complex<WorkflowActivitiEventTypeEnum, ActivitiEventListener>> temp = new ArrayList<>();
            for (WorkflowActivitiEventTypeEnum name : lis.eventType()) {
                temp.add(new Complex<>(name, lis));
            }
            return temp.stream();
        }).collect(Collectors.groupingBy(Complex::getFirst));
        GLOBAL_EVENT_LISTENER.putAll(collect);
        scanAnnotationMethod(WorkflowActivitiEventTypeEnum.PROCESS_STARTED, ActivitiProcessStart.class);//支持方法注解方式监听流程启动
        scanAnnotationMethod(WorkflowActivitiEventTypeEnum.PROCESS_COMPLETED, ActivitiProcessEnd.class);//支持方法注解方式监听流程完成
        scanAnnotationMethod(WorkflowActivitiEventTypeEnum.TASK_CREATED, ActivitiTaskCreated.class);//支持方法注解方式监听任务新办理消息
        scanAnnotationMethod(WorkflowActivitiEventTypeEnum.TASK_COMPLETED, ActivitiTaskCompleted.class);//支持方法注解方式监听任务办完消息
        scanAnnotationMethod(WorkflowActivitiEventTypeEnum.USER_EXPEDITE, ActivitiTaskExpedite.class);//支持方法注解方式监听任务催办消息

    }

    private void scanAnnotationMethod(WorkflowActivitiEventTypeEnum itxinfeiActivitiEventTypeEnum, Class aClass) {
        List<Complex<Method, Object>> temp = WorkflowAnnotationMethodManager.getAnnotationMethods(aClass);
        List<Complex<WorkflowActivitiEventTypeEnum, ActivitiEventListener>> list = GLOBAL_EVENT_LISTENER.getOrDefault(itxinfeiActivitiEventTypeEnum, new ArrayList<>());
        for (Complex<Method, Object> complex : temp) {
            ActivitiEventListener proxy = WorkflowAnnotationMethodManager.createProxy(complex.getSecond(), complex.getFirst(), ActivitiEventListener.class);
            list.add(new Complex<>(itxinfeiActivitiEventTypeEnum, proxy));
            // 自从测试一下。
//            proxy.onEvent(new WorkflowActivitiEvent());
        }
        GLOBAL_EVENT_LISTENER.put(itxinfeiActivitiEventTypeEnum, list);
    }
}
