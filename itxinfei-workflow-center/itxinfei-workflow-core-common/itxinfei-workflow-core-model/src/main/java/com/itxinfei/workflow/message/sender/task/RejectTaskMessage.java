package com.itxinfei.workflow.message.sender.task;

import com.itxinfei.workflow.api.client.task.RejectTask;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * RejectTaskMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 拒绝消息
 * @date: 2022/12/28 10:10
 */
@Data
public class RejectTaskMessage implements Message<RejectTask> {

    private final static String ID = HandlerIdClientEnum.TASK_REJECT_TASK.getId();

    private String id = ID;

    private MessageAuth messageAuth;

    private RejectTask palyload;

    private MessageConfig messageConfig;
}
