package com.itxinfei.workflow.process.activiti.listener;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.common.enums.EventOperationTypeEnum;
import com.itxinfei.workflow.common.enums.WorkflowActivitiEventTypeEnum;
import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.server.template.WorkflowServerApperanceTemplate;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.delegate.event.ActivitiEvent;
import org.activiti.engine.delegate.event.ActivitiEventListener;
import org.activiti.engine.delegate.event.impl.ActivitiEntityEventImpl;
import org.activiti.engine.impl.context.Context;
import org.activiti.engine.impl.interceptor.CommandContext;
import org.activiti.engine.impl.persistence.entity.*;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.runtime.ProcessInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/*
 * @author itxinfei（心飞为你飞）
 * @description 全局的事件向客户端分发器
 * @date 2023/5/28 12:29
 * @version 1.0
 **/
@Slf4j
@Component
public class GlobalEventListener implements ActivitiEventListener {

    @Autowired
    WorkflowServerApperanceTemplate itxinfeiServerApperanceTemplate;
    boolean failOnException = false;
    RepositoryService repositoryService;
    RuntimeService runtimeService;

    @Override
    public void onEvent(ActivitiEvent event) {
        if(StrUtil.isNotEmpty(event.getProcessDefinitionId())) {
            // 只有类中定义的事件，才传递到客户端
            WorkflowActivitiEventTypeEnum clientType = WorkflowActivitiEventTypeEnum.getTypesFromString(event.getType().name());
            if(clientType!=null) {
                CommandContext commandContext = Context.getCommandContext();
                if(repositoryService==null) {
                    repositoryService = commandContext.getProcessEngineConfiguration().getRepositoryService();
                    runtimeService = commandContext.getProcessEngineConfiguration().getRuntimeService();
                }
                WorkflowActivitiEvent itxinfeiActivitiEvent = WorkflowActivitiEventBuilder.builder()
                        .eventName(clientType.name())
                        .activitiEvent(event)
                        .build();
                itxinfeiActivitiEvent.setOperationType(EventOperationTypeEnum.GLOBAL_EVENT_NOTICE);
                String tenantId = getTenantId(event, itxinfeiActivitiEvent);
                if (StrUtil.isEmpty(tenantId)) {
                    log.info("====tenantId为空=========", event);
                } else {
                    notifyClient(tenantId, itxinfeiActivitiEvent);
                }
            }
        }else{
            log.info("全局事件{}:{},，没有定义ID,不推送到客户端~",event.getType(),event.getClass().getName());
        }
    }

    public String getTenantId(ActivitiEvent event,WorkflowActivitiEvent itxinfeiActivitiEvent){
        if(event instanceof ActivitiEntityEventImpl){
            ActivitiEntityEventImpl entity = (ActivitiEntityEventImpl) event;
            Object object = entity.getEntity();
            if(object instanceof ProcessDefinitionEntity){
                ProcessDefinitionEntity temp = (ProcessDefinitionEntity) object;
                return temp.getTenantId();
            }
            if(object instanceof IdentityLinkEntityImpl){
                IdentityLinkEntityImpl temp =(IdentityLinkEntityImpl) object;
                ProcessDefinitionEntity processDef = temp.getProcessDef();
                if(processDef!=null){
                    return processDef.getTenantId();
                }
                ExecutionEntity processInstance = temp.getProcessInstance();
                if(processInstance!=null){
                    object = processInstance;
                }
                TaskEntity task = temp.getTask();
                if(task!=null){
                    object = task;
                }
            }
            if(object instanceof ExecutionEntityImpl){
                ExecutionEntityImpl temp = (ExecutionEntityImpl)object;
                itxinfeiActivitiEvent.setBusinessKey(temp.getBusinessKey());
                itxinfeiActivitiEvent.setVariables(temp.getVariables());
                return temp.getTenantId();
            }
            if(object instanceof TaskEntityImpl){
                TaskEntityImpl temp = (TaskEntityImpl)object;
                itxinfeiActivitiEvent.setBusinessKey(temp.getBusinessKey());
                itxinfeiActivitiEvent.setVariables(temp.getVariables());
                return temp.getTenantId();
            }
            log.error("========未识别的类型=========="+object.getClass().getName());
        }
        return null;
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
