package com.itxinfei.workflow.message.sender.common;

import com.itxinfei.workflow.api.client.common.WorkflowVariable;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

import java.util.List;

/**
 * VariableMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: TODO
 * @date: 2022/12/28 10:10
 */
@Data
public class VariableMessage implements Message<List<WorkflowVariable>> {
    private String id;
    private MessageAuth messageAuth;
    private List<WorkflowVariable> palyload;
    private MessageConfig messageConfig;
}
