package com.itxinfei.workflow.client.handler.form;

import com.itxinfei.workflow.api.client.form.FormDefinition;
import com.itxinfei.workflow.api.client.form.GetFormDefinition;
import com.itxinfei.workflow.client.service.form.FormDefinitionService;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.form.GetFormDefinitionByIdMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

/**
 * Form_GetFormDefinitionHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 根据表单定义id获取表单定义信息
 * @date: 2022/12/28 10:10
 */
@Component
public class Form_GetFormDefinitionHandler implements CmdHandler<GetFormDefinitionByIdMessage> {


    @Autowired(required = false)
    @Lazy
    private FormDefinitionService formDefinitionService;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        GetFormDefinition getInfo = (GetFormDefinition) params.getPalyload();
        FormDefinition formDefinition = formDefinitionService.getFormDefinition(getInfo.getIds(), getInfo.getQuery());
        messageContext.setResult(new ConcurrentHashMap<>(1) {
            {
                put("res", formDefinition);
            }
        });
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.FROM_CLIENT_GET_FROM_DIFINITION.getId();
    }
}
