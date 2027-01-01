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
 * @description 业务人员流程验证
 * @date 2023/5/25 16:26
 * @version 1.0
 **/
@Component
public class PD_ProcessBisVerifDesignHandler  implements CmdHandler<ProcessDesignModelMessage> {

    @Autowired
    ActivitiDesignerService activitiDesignerService;

    @Override
    public void invoke(Message message, MessageContext messageContext) {
        activitiDesignerService.verification((ProcessDesignModelMessage) message,messageContext);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.PD_FLOW_M_VERIF_MODEL_FOR_BIS.getId();
    }
}
