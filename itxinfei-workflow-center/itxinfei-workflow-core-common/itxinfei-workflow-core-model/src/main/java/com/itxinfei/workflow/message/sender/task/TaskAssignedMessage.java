package com.itxinfei.workflow.message.sender.task;

import com.itxinfei.workflow.api.client.task.TaskAssigned;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * TaskAssignedMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 任务指派, 归还，交办消息
 * @date: 2022/12/28 10:10
 */
@Data
public class TaskAssignedMessage implements Message<TaskAssigned> {
    private String id = HandlerIdClientEnum.TASK_ASSIGNED_TASK.getId();
    private MessageAuth messageAuth;
    private TaskAssigned palyload;
    private MessageConfig messageConfig;
}
