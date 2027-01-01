package com.itxinfei.workflow.process.activiti.handler.model;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.processdefinition.ProcessDesignModelMessage;
import com.itxinfei.workflow.process.activiti.service.ActivitiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/*
 * @author itxinfei（心飞为你飞）
 * @description 启动开发流程设计
 * @date 2023/5/25 16:26
 * @version 1.0
 **/
@Component
public class PD_ProcessDevStartDesignHandler implements CmdHandler<ProcessDesignModelMessage> {

    @Autowired
    ActivitiService activitiService;

    @Override
    public void invoke(Message message, MessageContext messageContext) {
        activitiService.startByModel(message, messageContext,true);
    }


    @Override
    public String getId() {
        return HandlerIdClientEnum.PD_FLOW_M_START_MODEL_FOR_DEV.getId();
    }
}
