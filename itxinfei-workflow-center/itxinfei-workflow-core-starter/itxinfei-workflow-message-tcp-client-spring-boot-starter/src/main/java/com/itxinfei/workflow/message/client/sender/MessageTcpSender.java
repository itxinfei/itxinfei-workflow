package com.itxinfei.workflow.message.client.sender;

import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.client.perporties.MessageTcpClientProperties;
import com.itxinfei.workflow.message.client.service.TcpSenderService;
import com.itxinfei.workflow.message.sender.Sender;
import com.itxinfei.workflow.tcp.SyncTcpMessageLock;
import com.itxinfei.workflow.tcp.TcpMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;

import java.util.UUID;

/**
 * MessageTcpSender
 *
 * @author itxinfei（心飞为你飞）
 * @describe: tcp流程中心消息发送器
 * @date: 2023/5/15 15:44
 **/
@Order(-1)
@Slf4j
public class MessageTcpSender extends Sender {

    @Autowired
    TcpSenderService tcpSenderService;
    @Autowired
    MessageTcpClientProperties messageTcpClientProperties;

    @Override
    public void send(MessageContext messageContext, Message message) {
        TcpMessage tcpMessage = new TcpMessage();
        tcpMessage.setMessage(message);
        tcpMessage.setMessageId(UUID.randomUUID().toString());
        tcpSenderService.send(this, messageContext, tcpMessage);
        // 阻塞等待结果
        SyncTcpMessageLock syncTcpMessageLock = new SyncTcpMessageLock(messageContext,tcpMessage);
        syncTcpMessageLock.lock(messageTcpClientProperties.getReadTimeout());
    }

    @Override
    public String typeName() {
        return "tcp";
    }
}
