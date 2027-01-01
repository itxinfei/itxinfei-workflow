package com.itxinfei.workflow.message.sender.task;

import com.itxinfei.workflow.api.client.task.TiggerTask;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * SignTaskMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 信号任务标志位
 * @date: 2022/12/28 10:10
 */
@Data
public class TiggerTaskMessage implements Message<TiggerTask> {

    private final static String ID = HandlerIdClientEnum.TASK_TIGGER_TASK.getId();

    private String id = ID;

    private MessageAuth messageAuth;

    private TiggerTask palyload;

    private MessageConfig messageConfig;

}
