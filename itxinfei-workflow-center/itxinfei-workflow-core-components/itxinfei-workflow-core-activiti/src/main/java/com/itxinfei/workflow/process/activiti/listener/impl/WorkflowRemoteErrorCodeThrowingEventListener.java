package com.itxinfei.workflow.process.activiti.listener.impl;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.common.enums.EventOperationTypeEnum;
import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.process.activiti.listener.WorkflowActivitiEventBuilder;
import com.itxinfei.workflow.server.template.WorkflowServerApperanceTemplate;
import com.alibaba.fastjson.JSON;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.delegate.event.ActivitiEvent;
import org.activiti.engine.impl.bpmn.helper.ErrorThrowingEventListener;
import org.activiti.engine.impl.bpmn.helper.MessageThrowingEventListener;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.runtime.ProcessInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/*
 * @author itxinfei（心飞为你飞）
 * @description 抛出错误码等信息
 * @date 2023/5/28 10:18
 * @version 1.0
 **/
@Component
@Scope("prototype")
@Slf4j
@Data
public class WorkflowRemoteErrorCodeThrowingEventListener extends ErrorThrowingEventListener {
    @Autowired
    RepositoryService repositoryService;
    @Autowired
    WorkflowServerApperanceTemplate itxinfeiServerApperanceTemplate;
    boolean failOnException = false;
    @Autowired
    RuntimeService runtimeService;
    @Override
    public void onEvent(ActivitiEvent event) {
        if (isValidEvent(event)) {
            super.onEvent(event);
            WorkflowActivitiEvent itxinfeiActivitiEvent = WorkflowActivitiEventBuilder.builder()
                    .eventName(event.getType().name())
                    .targetName(errorCode)
                    .activitiEvent(event)
                    .build();
            itxinfeiActivitiEvent.setOperationType(EventOperationTypeEnum.ERROR_CODE_EVENT_NOTICE);
            ProcessDefinition processDefinition = repositoryService.getProcessDefinition(event.getProcessDefinitionId());
            if(StrUtil.isNotEmpty(event.getProcessInstanceId())){
                ProcessInstance processInstance = runtimeService.createProcessInstanceQuery().processInstanceId(event.getProcessInstanceId()).singleResult();
                if(processInstance!=null){
                    itxinfeiActivitiEvent.setBusinessKey(processInstance.getBusinessKey());
                    itxinfeiActivitiEvent.setVariables(processInstance.getProcessVariables());
                }
            }
            notifyClient(processDefinition.getTenantId(), itxinfeiActivitiEvent);
        }
    }

    public void notifyClient(String tenantId,WorkflowActivitiEvent itxinfeiActivitiEvent) {
        MessageContext messageContext = itxinfeiServerApperanceTemplate.eventActivitiProcessNotice(tenantId, itxinfeiActivitiEvent);
        log.trace("===========>:" + JSON.toJSONString(messageContext));
        failOnException = !messageContext.isSuccess();
    }

    @Override
    public boolean isFailOnException() {
        return failOnException;
    }

}
