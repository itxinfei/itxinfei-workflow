package com.itxinfei.workflow.client.handler.event;

import com.itxinfei.workflow.common.enums.EventOperationTypeEnum;
import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;

/*
 * @author itxinfei（心飞为你飞）
 * @description 服务器事件执行器
 * @date 2023/5/26 15:11
 * @version 1.0
 **/
public interface WorkflowEventExecuter {

    public EventOperationTypeEnum getType();

    void executer(WorkflowActivitiEvent itxinfeiActivitiEvent, Message message, MessageContext messageContext);
}
