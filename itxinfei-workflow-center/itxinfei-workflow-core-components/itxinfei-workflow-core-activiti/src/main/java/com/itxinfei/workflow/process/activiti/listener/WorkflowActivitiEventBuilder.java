package com.itxinfei.workflow.process.activiti.listener;

import com.itxinfei.workflow.common.enums.EventOperationTypeEnum;
import com.itxinfei.workflow.event.pojo.Field;
import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;
import com.itxinfei.workflow.message.MessageBuilder;
import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.DelegateTask;
import org.activiti.engine.delegate.event.ActivitiEvent;
import org.activiti.engine.impl.bpmn.parser.FieldDeclaration;
import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;

/*
 * @author itxinfei（心飞为你飞）
 * @description 推送到客户端执行的消息构建器
 * @date 2023/5/27 16:12
 * @version 1.0
 **/
public class WorkflowActivitiEventBuilder {

    private WorkflowActivitiEvent itxinfeiActivitiEvent = new WorkflowActivitiEvent();

    public static WorkflowActivitiEventBuilder builder(){
        return new WorkflowActivitiEventBuilder();
    }

    public WorkflowActivitiEventBuilder execution(DelegateExecution execution){
        itxinfeiActivitiEvent.setEventName(execution.getEventName());
        itxinfeiActivitiEvent.setProcessDefinitionId(execution.getProcessDefinitionId());
        itxinfeiActivitiEvent.setProcessInstanceId(execution.getProcessInstanceId());
        itxinfeiActivitiEvent.setOperationType(EventOperationTypeEnum.EXECUTE_CLASS);
        itxinfeiActivitiEvent.setVariables(execution.getVariables());
        itxinfeiActivitiEvent.setVariablesLocal(execution.getVariablesLocal());
        itxinfeiActivitiEvent.setBusinessKey(execution.getProcessInstanceBusinessKey());
        return this;
    }

    public WorkflowActivitiEventBuilder delegateTask(DelegateTask delegateTask){
        itxinfeiActivitiEvent.setEventName(delegateTask.getEventName());
        itxinfeiActivitiEvent.setProcessDefinitionId(delegateTask.getProcessDefinitionId());
        itxinfeiActivitiEvent.setProcessInstanceId(delegateTask.getProcessInstanceId());
        itxinfeiActivitiEvent.setExecutionId(delegateTask.getExecutionId());
        itxinfeiActivitiEvent.setOperationType(EventOperationTypeEnum.EXECUTE_CLASS);
        itxinfeiActivitiEvent.setVariables(delegateTask.getVariables());
        itxinfeiActivitiEvent.setVariablesLocal(delegateTask.getVariablesLocal());
        return this;
    }

    public WorkflowActivitiEventBuilder targetName(String className){
        itxinfeiActivitiEvent.setTargetName(className);
        return this;
    }

    public WorkflowActivitiEventBuilder fileds(List<FieldDeclaration> fields) {
        if(fields!=null){
            List<Field> fieldList = new ArrayList<>();
            for (FieldDeclaration field : fields) {
                Field f = new Field();
                BeanUtils.copyProperties(field,f);
                fieldList.add(f);
            }
            itxinfeiActivitiEvent.setFields(fieldList);
        }
        return this;
    }

    public WorkflowActivitiEvent build(){
        return itxinfeiActivitiEvent;
    }


    public WorkflowActivitiEventBuilder object(Object object) {
        if(object instanceof DelegateTask){
            DelegateTask delegateTask = (DelegateTask)object;
            return delegateTask(delegateTask);
        }
        if(object instanceof DelegateExecution){
            DelegateExecution execution = (DelegateExecution)object;
            return execution(execution);
        }
        return this;
    }

    public WorkflowActivitiEventBuilder eventName(String name) {
        itxinfeiActivitiEvent.setEventName(name);
        return this;
    }

    public WorkflowActivitiEventBuilder activitiEvent(ActivitiEvent event) {
        itxinfeiActivitiEvent.setProcessDefinitionId(event.getProcessDefinitionId());
        itxinfeiActivitiEvent.setExecutionId(event.getExecutionId());
        itxinfeiActivitiEvent.setProcessInstanceId(event.getProcessInstanceId());
        itxinfeiActivitiEvent.setEventData(event);
        return this;
    }
}
