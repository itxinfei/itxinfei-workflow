package com.itxinfei.workflow.message.server.service.impl;

import com.itxinfei.workflow.cmd.CmdExecuter;
import com.itxinfei.workflow.message.DefaultMessage;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.server.perporties.MessageTcpReceiverProperties;
import com.itxinfei.workflow.message.server.perporties.TcpReceiverSource;
import com.itxinfei.workflow.message.server.service.TcpAuthCheckService;
import com.itxinfei.workflow.message.server.service.TcpReceiverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;

import java.util.Map;

/*
 * @author itxinfei（心飞为你飞）
 * @description 实现消息的REST接收与执行
 * @date 2023/5/13 16:03
 * @version 1.0
 **/
public class TcpReceiverServiceImpl implements TcpReceiverService {

    @Autowired
    TcpAuthCheckService authService;
    @Autowired
    MessageTcpReceiverProperties messageHttpReceiverProperties;

    @Autowired
    private CmdExecuter cmdExecutor;

    @Override
    public MessageContext receiver(Message message) {
        String tenant = message.getMessageAuth().getTenant();
        Map<String, TcpReceiverSource> sources = messageHttpReceiverProperties.getSources();
        TcpReceiverSource httpReceiverSource = sources.get(tenant);
        Assert.notNull(httpReceiverSource, "未找到租户" + tenant + "的授权配置");
        authService.authCheck(message, httpReceiverSource);
        MessageContext executer = cmdExecutor.executer(message);
        return executer;
    }
}
