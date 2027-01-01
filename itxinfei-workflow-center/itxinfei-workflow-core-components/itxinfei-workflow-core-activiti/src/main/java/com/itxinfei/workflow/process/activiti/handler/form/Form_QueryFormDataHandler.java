package com.itxinfei.workflow.process.activiti.handler.form;

import com.itxinfei.workflow.api.client.form.FormSubmitData;
import com.itxinfei.workflow.api.client.form.GetFormDefinition;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.form.service.WorkflowFormModelService;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.form.FormSubmitDataMessage;
import com.itxinfei.workflow.message.sender.form.GetFormDefinitionByIdMessage;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowProcessFormMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 查询表单回显的数据
 * @date: 2022/12/28 10:10
 */
@Component
public class Form_QueryFormDataHandler implements CmdHandler<FormSubmitDataMessage> {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(Form_QueryFormDataHandler.class);

    @Autowired
    private WorkflowFormModelService itxinfeiFormModelService;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        try{
            itxinfeiFormModelService.queryFormData((FormSubmitDataMessage)params,messageContext);
        }catch (Exception e){
            log.error("查询表单回显数据失败", e);
            messageContext.addError("msg","服务器处理错误："+e.getMessage());
        }
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.FORM_GET_MY_FORM_DATA.getId();
    }
}
