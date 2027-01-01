package com.itxinfei.workflow.message.sender.task;

import com.itxinfei.workflow.api.client.task.WorkflowTask;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * TaskMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 任务
 * @date: 2022/12/28 10:10
 */
@Data
public class TaskMessage implements Message<WorkflowTask> {
    private String id;
    private MessageAuth messageAuth;
    private WorkflowTask palyload;
    private MessageConfig messageConfig;
}
