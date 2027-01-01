package com.itxinfei.workflow.message.server.service;

import com.itxinfei.workflow.message.DefaultMessage;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.server.perporties.TcpReceiverSource;

/*
 * @author itxinfei（心飞为你飞）
 * @description 验证Http请求是否合法
 * @date 2023/5/13 16:01
 * @version 1.0
 **/
public interface TcpAuthCheckService {

    /**
     * 验证请求的合法性
     *
     * @param message
     * @param tcpReceiverSource
     */
    public void authCheck(Message message, TcpReceiverSource tcpReceiverSource);


}
