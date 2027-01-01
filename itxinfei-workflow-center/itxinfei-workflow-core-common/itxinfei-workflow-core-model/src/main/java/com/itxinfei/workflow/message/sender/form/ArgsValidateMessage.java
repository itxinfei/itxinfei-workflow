package com.itxinfei.workflow.message.sender.form;

import com.itxinfei.workflow.api.client.form.ArgsValidated;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * ArgsValidateMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 参数校验消息类
 * @date: 2022/12/28 10:10
 */
@Data
public class ArgsValidateMessage implements Message<ArgsValidated> {
    private static final String ID = HandlerIdClientEnum.FORM_ARG_VALIDATED.getId();
    private String id = ID;
    private MessageAuth messageAuth;
    private ArgsValidated palyload;
    private MessageConfig messageConfig;
}
