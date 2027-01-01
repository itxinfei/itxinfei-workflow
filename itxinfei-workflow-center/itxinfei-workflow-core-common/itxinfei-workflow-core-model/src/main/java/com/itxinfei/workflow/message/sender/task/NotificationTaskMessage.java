package com.itxinfei.workflow.message.sender.task;

import com.itxinfei.workflow.api.client.task.NotificationTask;
import com.itxinfei.workflow.api.client.task.TaskAssigned;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 知会
 * @date: 2022/12/28 10:10
 */
@Data
public class NotificationTaskMessage implements Message<NotificationTask> {
    private String id = HandlerIdClientEnum.TASK_NOTIFICATION_TASK.getId();
    private MessageAuth messageAuth;
    private NotificationTask palyload;
    private MessageConfig messageConfig;
}
