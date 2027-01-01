package com.itxinfei.workflow.message.sender.form;

import com.itxinfei.workflow.api.client.form.GetFormDefinition;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * GetFormDefinitionByIdMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 获取表单定义的消息
 * @date: 2022/12/28 10:10
 */
@Data
public class GetFormDefinitionByIdMessage implements Message<GetFormDefinition> {
    private String id;
    private MessageAuth messageAuth;
    private GetFormDefinition palyload;
    private MessageConfig messageConfig;
}
