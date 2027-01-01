package com.itxinfei.workflow.message.client.service;

import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.Sender;
import com.itxinfei.workflow.tcp.TcpMessage;

/**
 * TcpSenderService
 * @author itxinfei（心飞为你飞）
 * @describe: tcp协议消息发送器
 * @date: 2023/5/15 15:45
 **/
public interface TcpSenderService {

    public void send(Sender sender, MessageContext messageContext, TcpMessage message);

}
