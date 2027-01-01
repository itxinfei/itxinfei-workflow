package com.itxinfei.workflow.message.sender.task;

import com.itxinfei.workflow.api.client.task.DelegateTask;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * DelegateTask
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 交办任务
 * @date: 2022/12/28 10:10
 */
@Data
public class DelegateTaskMessage implements Message<DelegateTask> {
    private final static String ID = HandlerIdClientEnum.TASK_DELEGATE_TASK.getId();

    private String id = ID;

    private MessageAuth messageAuth;

    private DelegateTask palyload;

    private MessageConfig messageConfig;
}