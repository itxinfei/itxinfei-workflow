package com.itxinfei.workflow.process.activiti.handler.form;

import com.itxinfei.workflow.api.client.form.ArgsValidated;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.form.service.WorkflowFormModelService;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.form.ArgsValidateMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

/**
 * Form_ArgValidatedHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 表单参数校验处理器
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class Form_ArgValidatedHandler implements CmdHandler<ArgsValidateMessage> {


    @Autowired
    private WorkflowFormModelService itxinfeiFormModelService;
    /**
     * 参数校验
     * @param params
     * @param messageContext
     */
    @Override
    public void invoke(Message params, MessageContext messageContext) {
        itxinfeiFormModelService.argsValidated((ArgsValidateMessage)params,messageContext);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.FORM_ARG_VALIDATED.getId();
    }
}
