package com.itxinfei.workflow.message.server.sender;

import com.itxinfei.workflow.common.SystemConstant;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.Sender;
import com.itxinfei.workflow.message.server.message.MessageSessionFactory;
import com.itxinfei.workflow.tcp.SyncTcpMessageLock;
import com.itxinfei.workflow.tcp.TcpConstants;
import com.itxinfei.workflow.tcp.TcpMessage;
import com.itxinfei.workflow.message.server.perporties.MessageTcpServerProperties;
import com.alibaba.fastjson.JSON;
import io.netty.channel.Channel;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.UUID;

/**
 * ServerTcpSender
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 服务端Tcp消息发送器
 * @date: 2022/12/28 10:10
 */
@Slf4j
public class ServerTcpSender extends Sender {

    @Autowired
    MessageTcpServerProperties messageTcpServerProperties;

    @Override
    public void send(MessageContext messageContext, Message message) {
        String tenant = message.getMessageAuth().getTenant();
        TcpMessage tcpMessage = new TcpMessage();
        tcpMessage.setMessage(message);
        tcpMessage.setMessageId(UUID.randomUUID().toString());

        //根据租户获取对应的tcp连接
        List<Channel> channels = MessageSessionFactory.getChannels(tenant);
        if(channels!=null&&channels.isEmpty()){
            return;
        }
        Channel channel = MessageSessionFactory.getChannels(tenant).get(0);
        ChannelFuture channelFuture = channel.writeAndFlush(JSON.toJSONString(tcpMessage) + SystemConstant.NETTY_MESSAGE_SUFFIX + TcpConstants.MESSAGE_DELIMITER);
        channelFuture.addListener((ChannelFutureListener) f->{
            Throwable cause = f.cause();
            if(cause!=null){
                log.error("TCP消息发送失败", cause);
            }
        });
        // 阻塞等待结果
        SyncTcpMessageLock syncTcpMessageLock = new SyncTcpMessageLock(messageContext,tcpMessage);
        syncTcpMessageLock.lock(messageTcpServerProperties.getReadTimeout());
    }

    @Override
    public String typeName() {
        return "tcp";
    }
}
