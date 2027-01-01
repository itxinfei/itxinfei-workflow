package com.itxinfei.workflow.message.http.receiver.sender.service;

import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.http.receiver.properties.HttpSenderSource;
import org.springframework.http.HttpHeaders;

/*
 * @author itxinfei（心飞为你飞）
 * @description 生成HttpService
 * @date 2023/5/13 16:01
 * @version 1.0
 **/
public interface HttpAuthService {

    /**
     * 发送消息时的授权信息创建
     *
     * @param headers
     * @param message
     */
    public void authCreate(HttpHeaders headers, Message message, HttpSenderSource httpSenderSource);


}
