package com.itxinfei.workflow.message.sender.common;

import com.itxinfei.workflow.api.client.common.PageInfo;
import com.itxinfei.workflow.api.server.common.UserInfo;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * UserInfoMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 获取用户信息的消息
 * @date: 2022/12/28 10:10
 */
@Data
public class UserInfoMessage implements Message<UserInfo> {

    private String id;
    private MessageAuth messageAuth;
    private UserInfo palyload;
    private MessageConfig messageConfig;
}