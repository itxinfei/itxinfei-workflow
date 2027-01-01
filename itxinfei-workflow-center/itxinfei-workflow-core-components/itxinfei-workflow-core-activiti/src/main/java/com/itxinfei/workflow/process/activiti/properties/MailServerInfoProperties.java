package com.itxinfei.workflow.process.activiti.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

/*
 * @author itxinfei（心飞为你飞）
 * @description 读取配置的租户邮件服务器
 * @date 2023/5/13 15:32
 * @version 1.0
 **/
@ConfigurationProperties(prefix = "itxinfei.message.mail")
@Data
public class MailServerInfoProperties {

    /**
     * 获取每个租户的邮件服务器地址
     */
    Map<String, MailServerInfo> servers;

}
