package com.itxinfei.workflow.message.sender;

import com.itxinfei.workflow.message.MessageCallback;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.Message;

/**
 * 消息发送器: 暴露给外部模块调用，进行消息的发送
 * @author itxinfei（心飞为你飞）
 */
public interface MessageSenderExecuter {

    /**
     * 发送消息
     * @param message
     * @return
     */
    public MessageContext sendMessage(Message message);

    /**
     * 异步发送
     * @param message
     * @param messageCallback
     */
    public void sendMessage(Message message, MessageCallback messageCallback);

}
