package com.itxinfei.workflow.message.sender.task;

import com.itxinfei.workflow.api.client.task.AddExecutionTask;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * AddExecutionTaskMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 加签任务消息
 * @date: 2022/12/28 10:10
 */
@Data
public class AddExecutionTaskMessage implements Message<AddExecutionTask> {

    private String id;

    private MessageAuth messageAuth;

    private AddExecutionTask palyload;

    private MessageConfig messageConfig;
}