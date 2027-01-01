package com.itxinfei.workflow.message.sender.task;

import com.itxinfei.workflow.api.client.task.AnyJumpTask;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * AnyJumpTaskMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 任意跳转对象，支持驳回、跳转、撤回、回退
 * @date: 2022/12/28 10:10
 */
@Data
public class AnyJumpTaskMessage implements Message<AnyJumpTask> {
    private final static String ID = HandlerIdClientEnum.TASK_ROLLBACK_TASK.getId();

    private String id = ID;

    private MessageAuth messageAuth;

    private AnyJumpTask palyload;

    private MessageConfig messageConfig;
}
