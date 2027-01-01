package com.itxinfei.workflow.server.template;

import com.itxinfei.workflow.api.client.common.VariableMethod;
import com.itxinfei.workflow.api.client.dto.FormServerDefinitionDTO;
import com.itxinfei.workflow.api.client.dto.VariablesResultDTO;
import com.itxinfei.workflow.api.client.form.FormDefinition;
import com.itxinfei.workflow.api.client.form.GetFormDefinition;
import com.itxinfei.workflow.api.server.common.UserInfo;
import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;
import com.itxinfei.workflow.message.MessageContext;

import java.util.List;
import java.util.Map;

/*
 * @author itxinfei（心飞为你飞）
 * @description 暴露的给上层使用的接口类
 * 1、flowM 流程定义相关
 * 2、flowB 流程办理相关
 * @date 2023/5/24 19:00
 * @version 1.0
 **/
public interface WorkflowServerApperanceTemplate {


    public MessageContext eventActivitiProcessNotice(String tenant, WorkflowActivitiEvent payload);


    /**
     * 获取用户信息--用户自定义变量
     *
     * @param customVariable
     * @return
     */
    List<String> getUserInfo(String tenantId, UserInfo customVariable);

    /**
     * 获取流程定义参数
     * @param getFormDefinition
     * @return
     */
    FormServerDefinitionDTO getFormDefinition(GetFormDefinition getFormDefinition);

    /**
     * 获取客户端方法变量
     * @param tenantId
     * @param palyload
     * @return
     */
    List<Map> getClientVariablesMethod(String tenantId, VariableMethod palyload);
}
