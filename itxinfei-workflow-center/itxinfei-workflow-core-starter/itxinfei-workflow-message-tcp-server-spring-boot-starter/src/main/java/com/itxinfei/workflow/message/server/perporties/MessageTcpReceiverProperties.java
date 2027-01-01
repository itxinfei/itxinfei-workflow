package com.itxinfei.workflow.message.server.perporties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

/*
 * @author itxinfei（心飞为你飞）
 * @description 读取配置的租户的远程调用地址
 * @date 2023/5/13 15:32
 * @version 1.0
 **/
@ConfigurationProperties(prefix = "itxinfei.message.tcp.receiver")
@Data
public class MessageTcpReceiverProperties {

    /**
     * 获取每个租户的远程调用地址
     */
    Map<String, TcpReceiverSource> sources;

}
