package com.itxinfei.workflow.tcp;

import com.itxinfei.workflow.message.Message;
import lombok.Data;

/*
 * @author itxinfei（心飞为你飞）
 * @description 包装TCP通信的消息
 * @date 2023/5/26 20:04
 * @version 1.0
 **/
@Data
public class TcpMessage {
    String messageId;
    Message message;
    boolean result;//是否是回复的结果消息
}
