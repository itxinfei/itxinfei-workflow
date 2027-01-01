package com.itxinfei.workflow.process.activiti.handler.model;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.processdefinition.ProcessDesignModelMessage;
import com.itxinfei.workflow.process.activiti.service.ActivitiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

;

/**
 * PD_ModelDeplomentHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 把设计部署
 * @date: 2022/12/28 10:10
 */
@Component
public class PD_ModelDeplomentHandler implements CmdHandler<ProcessDesignModelMessage> {

    @Autowired
    ActivitiService activitiService;

    /**
     * 上传流程定义文件并部署
     *
     * @param messageContext
     */
    @Override
    public void invoke(Message message, MessageContext messageContext) {
        activitiService.modelToDeploment(message, messageContext);
    }

    /**
     * 上传流程定义文件
     *
     * @return
     */
    @Override
    public String getId() {
        return HandlerIdClientEnum.PD_MODEL_TO_DEPLOYMENT.getId();
    }
}
