package com.itxinfei.workflow.process.activiti.handler.form;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.form.service.WorkflowFormModelService;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.form.CreateFormDefinitionMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Form_FormDefinitionHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 创建表单定义
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class Form_FormDefinitionHandler implements CmdHandler<CreateFormDefinitionMessage> {

    @Autowired
    private WorkflowFormModelService itxinfeiFormModelService;

    /**
     * 创建表单定义
     *
     * @param params
     * @param messageContext
     */
    @Override
    public void invoke(Message params, MessageContext messageContext) {
        try{
            itxinfeiFormModelService.saveFormDefinition((CreateFormDefinitionMessage) params,messageContext);
        }catch (Exception e){
            log.error("创建表单定义失败", e);
            messageContext.addError("msg","服务器处理错误："+e.getMessage());
        }
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.FORM_CREATE_FORM_DIFINITION.getId();
    }
}
