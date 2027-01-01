package com.itxinfei.workflow.message.http.sender.sender;

import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.http.sender.service.HttpSenderService;
import com.itxinfei.workflow.message.sender.Sender;
import org.springframework.beans.factory.annotation.Autowired;

/*
 * @author itxinfei（心飞为你飞）
 * @description Http消息发送器实现
 * @date 2023/5/13 15:34
 * @version 1.0
 **/
public class MessageHttpSender extends Sender {

    @Autowired
    HttpSenderService httpSenderService;
    @Override
    public void send(MessageContext messageContext, Message message) {
        httpSenderService.send(this,messageContext,message);
    }

    @Override
    public String typeName() {
        return "http";
    }
}
