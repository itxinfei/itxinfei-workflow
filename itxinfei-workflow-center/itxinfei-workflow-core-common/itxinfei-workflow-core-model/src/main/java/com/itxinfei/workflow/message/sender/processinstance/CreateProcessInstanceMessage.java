package com.itxinfei.workflow.message.sender.processinstance;

import com.itxinfei.workflow.api.client.processinstance.CreateProcessInstance;
import com.itxinfei.workflow.api.client.processinstance.WorkflowProcessInstance;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * CreateProcessInstanceMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 创建流程实例消息对象
 * @date: 2022/12/28 10:10
 */
@Data
public class CreateProcessInstanceMessage implements Message<CreateProcessInstance> {
    private String id;
    private MessageAuth messageAuth;
    private CreateProcessInstance palyload;
    private MessageConfig messageConfig;
}
