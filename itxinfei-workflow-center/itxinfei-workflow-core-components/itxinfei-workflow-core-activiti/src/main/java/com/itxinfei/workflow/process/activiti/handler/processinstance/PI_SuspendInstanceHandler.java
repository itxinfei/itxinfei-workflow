package com.itxinfei.workflow.process.activiti.handler.processinstance;

import com.itxinfei.workflow.api.client.processinstance.WorkflowProcessInstance;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.processinstance.WorkflowProcessInstanceMessage;
import org.activiti.api.process.model.ProcessInstance;
import org.activiti.api.process.model.builders.ProcessPayloadBuilder;
import org.activiti.api.process.runtime.ProcessRuntime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


/**
 * SuspendInstance
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 挂起流程实例
 * @date: 2022/12/28 10:10
 */
@Component
public class PI_SuspendInstanceHandler implements CmdHandler<WorkflowProcessInstanceMessage> {

    @Autowired
    private ProcessRuntime processRuntime;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        WorkflowProcessInstance jsonObject = (WorkflowProcessInstance) params.getPalyload();
        ProcessInstance processInstance = processRuntime.suspend(ProcessPayloadBuilder
                .suspend()
                .withProcessInstanceId(jsonObject.getId())
                .build()
        );
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.PI_SUSPEND_INSTANCE.getId();
    }
}
