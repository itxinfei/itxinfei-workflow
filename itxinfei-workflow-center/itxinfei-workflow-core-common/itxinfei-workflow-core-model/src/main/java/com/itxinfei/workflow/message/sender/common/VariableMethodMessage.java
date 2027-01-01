package com.itxinfei.workflow.message.sender.common;

import com.itxinfei.workflow.api.client.common.VariableMethod;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * VariableMethodMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 服务变量消息方法
 * @date: 2022/12/28 10:10
 */
@Data
public class VariableMethodMessage implements Message<VariableMethod> {
    private String id;
    private MessageAuth messageAuth;
    private VariableMethod palyload;
    private MessageConfig messageConfig;
}
