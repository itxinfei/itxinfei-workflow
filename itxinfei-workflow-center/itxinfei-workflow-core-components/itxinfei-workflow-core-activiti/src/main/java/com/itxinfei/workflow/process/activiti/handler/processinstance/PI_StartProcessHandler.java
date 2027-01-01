package com.itxinfei.workflow.process.activiti.handler.processinstance;

import com.itxinfei.workflow.api.client.processinstance.WorkflowProcessInstance;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.processinstance.WorkflowProcessInstanceMessage;
import org.activiti.api.process.model.builders.ProcessPayloadBuilder;
import org.activiti.api.process.model.builders.StartProcessPayloadBuilder;
import org.activiti.api.process.model.payloads.StartProcessPayload;
import org.activiti.api.process.runtime.ProcessRuntime;
import org.activiti.engine.RepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

/**
 * StartProcess
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 启动流程实例
 * @date: 2022/12/28 10:10
 */
@Component
public class PI_StartProcessHandler implements CmdHandler<WorkflowProcessInstanceMessage> {

    @Autowired
    private ProcessRuntime processRuntime;

    @Autowired
    private RepositoryService repositoryService;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        WorkflowProcessInstance palyload = (WorkflowProcessInstance) params.getPalyload();
        StartProcessPayloadBuilder startProcessPayloadBuilder = ProcessPayloadBuilder
                .start()
                .withProcessDefinitionId(palyload.getId())
                .withName(palyload.getName())
                .withVariables(palyload.getVariables());
        //设置系统内置的流程变量
        StartProcessPayload build = startProcessPayloadBuilder.build();
        messageContext.setResult(new ConcurrentHashMap<>() {
            {
                put("data", build);
            }
        });
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.PI_START_PROCESS.getId();
    }
}
