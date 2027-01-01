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

import java.util.concurrent.ConcurrentHashMap;

;

/**
 * DeleteInstance
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 删除流程实例
 * @date: 2022/12/28 10:10
 */
@Component
public class PI_DeleteInstanceHandler implements CmdHandler<WorkflowProcessInstanceMessage> {
    @Autowired
    private ProcessRuntime processRuntime;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        WorkflowProcessInstance palyload = (WorkflowProcessInstance) params.getPalyload();
        ProcessInstance processInstance = processRuntime.delete(ProcessPayloadBuilder
                .delete()
                .withProcessInstanceId(palyload.getId())
                .build()
        );
        messageContext.setResult(new ConcurrentHashMap<>() {
            {
                put("data", processInstance.getId());
            }
        });
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.PI_DETE_INSTANCE.getId();
    }
}
