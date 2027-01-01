package com.itxinfei.workflow.message;

/*
 * @author itxinfei（心飞为你飞）
 * @description 消息的发送和成功之后，回调业务的类
 * @date 2023/5/12 21:39
 * @version 1.0
 **/
public interface MessageCallback {
    void callback(MessageContext messageContext,Message message);

}
