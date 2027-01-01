package com.itxinfei.workflow.message.sender.task;

import com.itxinfei.workflow.api.client.task.ApproveTask;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * ApproveTaskMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 同意任务发送的消息
 * @date: 2022/12/28 10:10
 */
@Data
public class ApproveTaskMessage implements Message<ApproveTask> {

    private final static String ID = HandlerIdClientEnum.TASK_APPROVE_TASK.getId();

    private String id = ID;

    private MessageAuth messageAuth;

    private ApproveTask palyload;

    private MessageConfig messageConfig;
}
