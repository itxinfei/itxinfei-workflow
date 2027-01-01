package com.itxinfei.workflow.cmd.interceptor;

import cn.hutool.core.lang.Assert;
import com.itxinfei.workflow.cmd.chains.CmdInterceptor;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * LogInterceptor
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 异步插入数据库
 * @date: 2022/12/28 10:10
 */
@Order(1)
@Async
public class LogInterceptor extends CmdInterceptor {
    @Override
    public void invoke(MessageContext messageContext, Message message) {
        Assert.notNull(message,"LogInterceptor模块执行了且消息不能为空");
    }
}
