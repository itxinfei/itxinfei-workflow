package com.itxinfei.workflow.message.http.receiver.service;

import com.itxinfei.workflow.message.DefaultMessage;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.Sender;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/*
 * @author itxinfei（心飞为你飞）
 * @description HTTP接收器的Service
 * @date 2023/5/13 16:01
 * @version 1.0
 **/
public interface HttpReceiverService {

    public MessageContext receiver(DefaultMessage message,
                         HttpServletRequest request, HttpServletResponse response);

}
