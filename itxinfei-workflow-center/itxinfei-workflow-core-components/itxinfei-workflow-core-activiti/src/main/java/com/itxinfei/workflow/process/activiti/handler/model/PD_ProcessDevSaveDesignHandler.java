package com.itxinfei.workflow.process.activiti.handler.model;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.processdefinition.ProcessDesignModelMessage;
import com.itxinfei.workflow.process.activiti.service.ActivitiDesignerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/*
 * @author itxinfei（心飞为你飞）
 * @description 开发人员流程设计模式
 * @date 2023/5/25 16:26
 * @version 1.0
 **/
@Component
public class PD_ProcessDevSaveDesignHandler implements CmdHandler<ProcessDesignModelMessage> {

    @Autowired
    ActivitiDesignerService activitiDesignerService;

    @Override
    public String getId() {
        return HandlerIdClientEnum.PD_FLOW_M_SAVE_MODEL_FOR_DEV.getId();
    }

    @Override
    public void invoke(Message<ProcessDesignModelMessage> message, MessageContext messageContext) {
        activitiDesignerService.saveDev(message, messageContext);
    }

}
