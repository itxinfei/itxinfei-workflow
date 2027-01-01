package com.itxinfei.workflow.message.http.sender.service;

import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.Sender;

/*
 * @author itxinfei（心飞为你飞）
 * @description HTTP发送器的Service
 * @date 2023/5/13 16:01
 * @version 1.0
 **/
public interface HttpSenderService {

    public void send(Sender sender, MessageContext messageContext, Message message);

}
