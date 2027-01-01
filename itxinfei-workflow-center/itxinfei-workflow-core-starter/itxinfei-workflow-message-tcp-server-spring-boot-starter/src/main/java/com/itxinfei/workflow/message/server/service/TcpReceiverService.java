package com.itxinfei.workflow.message.server.service;

import com.itxinfei.workflow.message.DefaultMessage;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;

/*
 * @author itxinfei（心飞为你飞）
 * @description HTTP接收器的Service
 * @date 2023/5/13 16:01
 * @version 1.0
 **/
public interface TcpReceiverService {

    public MessageContext receiver(Message message);
}
