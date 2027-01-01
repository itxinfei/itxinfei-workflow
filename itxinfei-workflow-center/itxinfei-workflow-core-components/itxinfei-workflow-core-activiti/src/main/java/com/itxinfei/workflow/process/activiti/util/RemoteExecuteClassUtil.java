package com.itxinfei.workflow.process.activiti.util;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.WorkflowProcessConstants;
import com.itxinfei.workflow.common.enums.EventOperationTypeEnum;
import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.process.activiti.listener.WorkflowActivitiEventBuilder;
import com.itxinfei.workflow.server.template.WorkflowServerApperanceTemplate;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.delegate.BpmnError;
import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.DelegateTask;
import org.activiti.engine.delegate.VariableScope;
import org.activiti.engine.impl.bpmn.parser.FieldDeclaration;
import org.activiti.engine.runtime.ProcessInstance;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/*
 * @author itxinfei（心飞为你飞）
 * @description 远程客户端执行类处理
 * @date 2023/5/29 17:59
 * @version 1.0
 **/
@Slf4j
public class RemoteExecuteClassUtil {

    private static Map parseMessageContext(MessageContext messageContext, VariableScope variableScope, boolean isSave){
        if(!messageContext.isSuccess()){
            ConcurrentHashMap<String, Object> error = messageContext.getError();
            if(error.containsKey(WorkflowProcessConstants.BPMN_ERROR)){
                throw new BpmnError((String) error.get(WorkflowProcessConstants.BPMN_ERROR));
            }
            throw new RuntimeException(""+messageContext.getError().get(EventOperationTypeEnum.EXECUTE_CLASS.name()));
        }else{
            Object result = messageContext.getResult().get(EventOperationTypeEnum.EXECUTE_CLASS.name());
            if(result instanceof Map){
                Map map = (Map) result;
                if(isSave) {
                    variableScope.setVariables(map);
                }
                return map;
            }
            if(result instanceof JSONObject){
                JSONObject jsonObject =(JSONObject)result;
                HashMap map = jsonObject.toJavaObject(HashMap.class);
                if(isSave) {
                    variableScope.setVariables(map);
                }
                return map;
            }
        }
        return null;
    }

    public static Map notifyClient(WorkflowServerApperanceTemplate itxinfeiServerApperanceTemplate,
                                   RuntimeService runtimeService,
                                   String tenantId, WorkflowActivitiEvent itxinfeiActivitiEvent, VariableScope variableScope, boolean isSave) {
        // 统一填充businessKey
        if(StrUtil.isEmpty(itxinfeiActivitiEvent.getBusinessKey())&&StrUtil.isNotEmpty(itxinfeiActivitiEvent.getProcessInstanceId())){
            ProcessInstance processInstance = runtimeService.createProcessInstanceQuery().processInstanceId(itxinfeiActivitiEvent.getProcessInstanceId()).singleResult();
            if(processInstance!=null){
                itxinfeiActivitiEvent.setBusinessKey(processInstance.getBusinessKey());
                itxinfeiActivitiEvent.setVariables(processInstance.getProcessVariables());
            }
        }
        MessageContext messageContext = itxinfeiServerApperanceTemplate.eventActivitiProcessNotice(tenantId, itxinfeiActivitiEvent);
        log.trace("===========>:" + JSON.toJSONString(messageContext));
        return parseMessageContext(messageContext,variableScope,isSave);
    }

    /**
     * @param itxinfeiServerApperanceTemplate
     * @param runtimeService
     * @param execution
     * @param className
     * @param fieldDeclarations
     * @param isSave
     * @return
     */
    public static Map notifyClient(WorkflowServerApperanceTemplate itxinfeiServerApperanceTemplate,
                                   RuntimeService runtimeService,
                                   DelegateExecution execution,
                                   String className,
                                   List<FieldDeclaration> fieldDeclarations,
                                   boolean isSave) {
        WorkflowActivitiEvent itxinfeiActivitiEvent = WorkflowActivitiEventBuilder.builder()
                .execution(execution)
                .targetName(className)
                .fileds(fieldDeclarations)
                .build();
        return notifyClient(itxinfeiServerApperanceTemplate,runtimeService,execution.getTenantId(),itxinfeiActivitiEvent,execution,true);
    }


    public static Map notifyClient(WorkflowServerApperanceTemplate itxinfeiServerApperanceTemplate, RuntimeService runtimeService,
                                    DelegateTask delegateTask, String className, List<FieldDeclaration> fieldDeclarations, boolean b) {
        WorkflowActivitiEvent itxinfeiActivitiEvent = WorkflowActivitiEventBuilder.builder()
                .delegateTask(delegateTask)
                .targetName(className)
                .fileds(fieldDeclarations)
                .build();
        return notifyClient(itxinfeiServerApperanceTemplate,runtimeService,delegateTask.getTenantId(),itxinfeiActivitiEvent,delegateTask,true);
    }
}
