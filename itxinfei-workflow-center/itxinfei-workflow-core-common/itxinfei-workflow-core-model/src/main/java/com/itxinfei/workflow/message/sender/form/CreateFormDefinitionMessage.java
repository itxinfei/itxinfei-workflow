package com.itxinfei.workflow.message.sender.form;

import com.itxinfei.workflow.api.client.form.CreateFormDefinition;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * CreateFormDefinitionMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 创建表单定义消息类
 * @date: 2022/12/28 10:10
 */
@Data
public class CreateFormDefinitionMessage implements Message<CreateFormDefinition> {
    private static final String ID = HandlerIdClientEnum.FORM_CREATE_FORM_DIFINITION.getId();
    private String id = ID;
    private MessageAuth messageAuth;
    private CreateFormDefinition palyload;
    private MessageConfig messageConfig;
}
