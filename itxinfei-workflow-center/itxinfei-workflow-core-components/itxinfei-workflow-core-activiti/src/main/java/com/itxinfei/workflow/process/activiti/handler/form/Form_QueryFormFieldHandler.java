package com.itxinfei.workflow.process.activiti.handler.form;

import com.itxinfei.workflow.api.client.form.GetFormDefinition;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.form.service.WorkflowFormModelService;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.form.GetFormDefinitionByIdMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 查询表单的字段结构数据
 * @date: 2022/12/28 10:10
 */
@Component
public class Form_QueryFormFieldHandler implements CmdHandler<GetFormDefinitionByIdMessage> {

    @Autowired
    private WorkflowFormModelService itxinfeiFormModelService;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        GetFormDefinition formDefinition = (GetFormDefinition) params.getPalyload();
        itxinfeiFormModelService.queryFormField(formDefinition,messageContext);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.FORM_GET_MY_FORM_FIELD.getId();
    }
}
