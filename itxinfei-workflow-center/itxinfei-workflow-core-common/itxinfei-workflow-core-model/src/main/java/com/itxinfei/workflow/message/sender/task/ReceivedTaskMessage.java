package com.itxinfei.workflow.message.sender.task;

import com.itxinfei.workflow.api.client.task.ReceivedTask;
import com.itxinfei.workflow.api.client.task.TiggerTask;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * ReceivedTaskMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 触发任务
 * @date: 2022/12/28 10:10
 */
@Data
public class ReceivedTaskMessage implements Message<ReceivedTask> {

    private final static String ID = HandlerIdClientEnum.TASK_RECEIVED_TASK.getId();

    private String id = ID;

    private MessageAuth messageAuth;

    private ReceivedTask palyload;

    private MessageConfig messageConfig;

}
