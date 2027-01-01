package com.itxinfei.workflow.message.http.receiver.service.impl;

import com.itxinfei.workflow.cmd.CmdExecuter;
import com.itxinfei.workflow.message.DefaultMessage;
import com.itxinfei.workflow.message.http.receiver.properties.HttpReceiverSource;
import com.itxinfei.workflow.message.http.receiver.properties.MessageHttpReceiverProperties;
import com.itxinfei.workflow.message.http.receiver.service.HttpAuthCheckService;
import com.itxinfei.workflow.message.http.receiver.service.HttpReceiverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;
import com.itxinfei.workflow.message.MessageContext;
/*
 * @author itxinfei（心飞为你飞）
 * @description 实现消息的REST接收与执行
 * @date 2023/5/13 16:03
 * @version 1.0
 **/
public class HttpReceiverServiceImpl implements HttpReceiverService {

    @Autowired
    HttpAuthCheckService httpAuthService;
    @Autowired
    MessageHttpReceiverProperties messageHttpReceiverProperties;

    @Autowired
    private CmdExecuter cmdExecutor;

    @Override
    public MessageContext receiver(DefaultMessage message, HttpServletRequest request, HttpServletResponse response) {
        String tenant = message.getMessageAuth().getTenant();
        Map<String, HttpReceiverSource> sources = messageHttpReceiverProperties.getSources();
        HttpReceiverSource httpReceiverSource = sources.get(tenant);
        if(httpReceiverSource==null){
            MessageContext messageContext = new MessageContext();
            messageContext.addError("msg","请联系管理员配置["+tenant+"]租户的授权信息，["+tenant+"]才能使用该功能");
            return messageContext;
        }
//        Assert.notNull(httpReceiverSource,"未找到租户"+tenant+"的授权配置");
        httpAuthService.authCheck(request,response,message,httpReceiverSource);
        return cmdExecutor.executer(message);
    }
}
