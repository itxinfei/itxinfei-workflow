package com.itxinfei.workflow.message.http.receiver.service;

import com.itxinfei.workflow.message.DefaultMessage;
import com.itxinfei.workflow.message.http.receiver.properties.HttpReceiverSource;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/*
 * @author itxinfei（心飞为你飞）
 * @description 验证Http请求是否合法
 * @date 2023/5/13 16:01
 * @version 1.0
 **/
public interface HttpAuthCheckService {

    /**
     * 验证请求的合法性
     * @param request
     * @param response
     * @param message
     * @param httpSenderSource
     */
    public void authCheck(HttpServletRequest request, HttpServletResponse response, DefaultMessage message, HttpReceiverSource httpSenderSource);


}
