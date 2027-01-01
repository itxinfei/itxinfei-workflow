package com.itxinfei.workflow.message.sender.processinstance;

import com.itxinfei.workflow.api.client.processinstance.WorkflowProcessInstance;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * WorkflowProcessInstanceMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 流程实例消息
 * @date: 2022/12/28 10:10
 */
@Data
public class WorkflowProcessInstanceMessage implements Message<WorkflowProcessInstance> {
    private String id;
    private MessageAuth messageAuth;
    private WorkflowProcessInstance palyload;
    private MessageConfig messageConfig;
}
