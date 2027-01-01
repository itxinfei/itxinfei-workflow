package com.itxinfei.workflow.event.mess;

import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;
import com.itxinfei.workflow.handler.HandlerIdServerEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/*
 * @author itxinfei（心飞为你飞）
 * @description 流程消息，用于通知到客户端
 * @date 2023/5/26 13:19
 * @version 1.0
 **/
@Data
public class WorkflowActivitiEventMessage implements Message<WorkflowActivitiEvent> {
    public final static String ID = HandlerIdServerEnum.EVENT_ACTIVITI_PROCESS_NOTICE.getId();
    private String id = ID;
    private MessageAuth messageAuth;
    private WorkflowActivitiEvent palyload;
    private MessageConfig messageConfig;
}
