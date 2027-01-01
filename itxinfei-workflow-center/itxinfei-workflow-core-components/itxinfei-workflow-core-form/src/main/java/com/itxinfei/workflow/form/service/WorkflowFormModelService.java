package com.itxinfei.workflow.form.service;

import com.itxinfei.workflow.api.client.dto.FormServerDefinitionDTO;
import com.itxinfei.workflow.api.client.form.*;
import com.itxinfei.workflow.form.pojo.WorkflowFormTableFields;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.form.ArgsValidateMessage;
import com.itxinfei.workflow.message.sender.form.CreateFormDefinitionMessage;
import com.itxinfei.workflow.message.sender.form.FormDataListMessage;
import com.itxinfei.workflow.message.sender.form.FormSubmitDataMessage;

import java.util.List;

/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 设计表单的保存与更新
 * @date: 2022/12/28 10:10
 */
public interface WorkflowFormModelService {

    /**
     * 保存或更新表单定义
     *
     */
    public void saveFormDefinition(CreateFormDefinitionMessage message, MessageContext messageContext);

    void queryForm(GetFormDefinition formDefinition, MessageContext messageContext);

    /**
     * 流程配置时获取的表单内容
     */
     List<FormServerDefinitionDTO> queryFormInfo(GetFormDefinition formDefinition, MessageContext messageContext) ;

    void submitFormData(FormSubmitDataMessage params, MessageContext messageContext) throws Exception;

    WorkflowFormTableFields findWorkflowFormTableFields(List<WorkflowFormTableFields> itxinfeiFormTables, String key );


    void argsValidated(ArgsValidateMessage params, MessageContext messageContext);

    void queryFormData(FormSubmitDataMessage params, MessageContext messageContext);

    void deleteByModelId(String modelId);

    void queryFormField(GetFormDefinition formDefinition, MessageContext messageContext);

    void copyFormData(String formId, String oldDataId, String newDataId);

    void queryAutoFillData(FormSubmitDataMessage params, MessageContext messageContext);
}
