package com.itxinfei.workflow.message.sys;

import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import com.itxinfei.workflow.message.sys.pojo.UserApp;
import lombok.Data;

/**
 *
 * @author itxinfei（心飞为你飞）
 * @date: 2022/12/28 10:10
 */
@Data
public class UserAppMessage implements Message<UserApp> {
    private String id;
    private MessageAuth messageAuth;
    private UserApp palyload;
    private MessageConfig messageConfig;
}
