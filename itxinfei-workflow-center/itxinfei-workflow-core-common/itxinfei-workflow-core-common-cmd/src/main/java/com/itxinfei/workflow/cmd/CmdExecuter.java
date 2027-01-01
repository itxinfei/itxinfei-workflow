package com.itxinfei.workflow.cmd;

import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageCallback;
import com.itxinfei.workflow.message.MessageContext;

/**
 * CmdExecuter
 * @author itxinfei（心飞为你飞）
 * @describe: 流程拦截器统一入口
 * @date: 2023/5/13 23:13
 **/
public interface CmdExecuter {

    /**
     * 同步开始处理拦截器
     * @param message
     * @return
     */
    public MessageContext executer(Message message);

    /**
     * 异步开始处理拦截器
     * @param message
     * @param messageCallback
     */
    public void executer(Message message, MessageCallback messageCallback);
}