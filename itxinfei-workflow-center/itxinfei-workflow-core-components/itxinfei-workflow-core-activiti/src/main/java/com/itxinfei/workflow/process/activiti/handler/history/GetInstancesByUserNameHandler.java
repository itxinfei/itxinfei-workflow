package com.itxinfei.workflow.process.activiti.handler.history;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;

/**
 * GetInstancesByUserNameHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 获取用户历史handler
 * @date: 2022/12/28 10:10
 */
public class GetInstancesByUserNameHandler implements CmdHandler {

    @Override
    public void invoke(Message params, MessageContext messageContext) {

    }

    @Override
    public String getId() {
        return null;
    }
}
