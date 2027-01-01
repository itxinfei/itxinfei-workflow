package com.itxinfei.workflow.server.template.impl;

import com.itxinfei.workflow.api.client.common.VariableMethod;
import com.itxinfei.workflow.api.client.dto.FormServerDefinitionDTO;
import com.itxinfei.workflow.api.client.dto.VariablesResultDTO;
import com.itxinfei.workflow.api.client.form.FormDefinition;
import com.itxinfei.workflow.api.client.form.GetFormDefinition;
import com.itxinfei.workflow.api.server.common.UserInfo;
import com.itxinfei.workflow.event.mess.WorkflowActivitiEventMessage;
import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageBuilder;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.MessageSenderExecuter;
import com.itxinfei.workflow.message.sender.common.UserInfoMessage;
import com.itxinfei.workflow.message.sender.common.VariableMethodMessage;
import com.itxinfei.workflow.message.sender.form.GetFormDefinitionByIdMessage;
import com.itxinfei.workflow.server.template.WorkflowServerApperanceTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/*
 * @author itxinfei（心飞为你飞）
 * @description 统一处理流程服务端回调客户端相关
 * @date 2023/5/24 19:43
 * @version 1.0
 **/
public class WorkflowServerApperanceTemplateImpl implements WorkflowServerApperanceTemplate {

    @Autowired
    MessageSenderExecuter messageSenderExecuter;


    /**
     * 通知客户端信息
     *
     * @param payload
     */
    public MessageContext eventActivitiProcessNotice(String tenetId, WorkflowActivitiEvent payload) {
        Message message = MessageBuilder.builder().id(WorkflowActivitiEventMessage.ID).palyload(payload).tenant(tenetId)
                .build(WorkflowActivitiEventMessage.class);
        return messageSenderExecuter.sendMessage(message);
    }

    /**
     * 获取用户信息，用户自定义
     *
     * @param tenetId
     * @param payload
     * @return
     */
    @Override
    public List<String> getUserInfo(String tenetId, UserInfo payload) {
        Message message = MessageBuilder.builder().id(HandlerIdClientEnum.CUSTOM_VARIABLES.getId()).palyload(payload).tenant(tenetId)
                .build(UserInfoMessage.class);
        ConcurrentHashMap<String, Object> result = messageSenderExecuter.sendMessage(message).getResult();
        return result.get("list") != null ? (List<String>) result.get("list") : null;
    }

    /**
     * 获取表单定义
     * @param getFormDefinition
     */
    @Override
    public FormServerDefinitionDTO getFormDefinition(GetFormDefinition getFormDefinition) {
        //TODO 未实现先写死租户为itxinfei_tenet
        String tenantId = "itxinfei_tenet";
        Message message = MessageBuilder.builder().id(HandlerIdClientEnum.CUSTOM_VARIABLES.getId()).palyload(getFormDefinition).tenant(tenantId)
                .build(GetFormDefinitionByIdMessage.class);
        ConcurrentHashMap<String, Object> result = messageSenderExecuter.sendMessage(message).getResult();
        return result.get("res") != null ? (FormServerDefinitionDTO) result.get("res") : null;
    }


    @Override
    public List<Map> getClientVariablesMethod(String tenantId, VariableMethod palyload) {
        Message message = MessageBuilder.builder().id(HandlerIdClientEnum.CUSTOM_VARIABLES_METHOD.getId()).palyload(palyload).tenant(tenantId)
                .build(VariableMethodMessage.class);
        ConcurrentHashMap<String, Object> result = messageSenderExecuter.sendMessage(message).getResult();
        return result.get("flag") != null ? (List<Map>) result.get("flag") : null;
    }
}
