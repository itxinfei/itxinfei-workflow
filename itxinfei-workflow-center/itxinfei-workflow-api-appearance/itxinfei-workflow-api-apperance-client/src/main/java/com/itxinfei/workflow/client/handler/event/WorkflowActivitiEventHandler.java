package com.itxinfei.workflow.client.handler.event;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.common.enums.EventOperationTypeEnum;
import com.itxinfei.workflow.event.mess.WorkflowActivitiEventMessage;
import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;
import com.itxinfei.workflow.handler.HandlerIdServerEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/*
 * @author itxinfei（心飞为你飞）
 * @description 服务器发送给客户端的事件执行器
 * @date 2023/5/26 15:00
 * @version 1.0
 **/
@Component
@Slf4j
public class WorkflowActivitiEventHandler implements CmdHandler<WorkflowActivitiEventMessage>, ApplicationContextAware {

    private final static Map<EventOperationTypeEnum, WorkflowEventExecuter> MAPS = new HashMap<>();

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        WorkflowActivitiEvent palyload = (WorkflowActivitiEvent) params.getPalyload();
        WorkflowEventExecuter itxinfeiEventExecuter = MAPS.get(palyload.getOperationType());
        if (itxinfeiEventExecuter != null) {
            itxinfeiEventExecuter.executer(palyload, params, messageContext);
        } else {
            log.warn("未找到对应的事件执行器：" + palyload.getOperationType());
        }
    }

    @Override
    public String getId() {
        return HandlerIdServerEnum.EVENT_ACTIVITI_PROCESS_NOTICE.getId();
    }


    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        String[] beanNamesForType = applicationContext.getBeanNamesForType(WorkflowEventExecuter.class);
        for (String name : beanNamesForType) {
            WorkflowEventExecuter bean = applicationContext.getBean(name, WorkflowEventExecuter.class);
            MAPS.put(bean.getType(), bean);
        }
    }
}
