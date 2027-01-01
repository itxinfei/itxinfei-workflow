package com.itxinfei.workflow.process.activiti.service;

import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.form.FormDataListMessage;

/*
 * @author itxinfei（心飞为你飞）
 * @description 表单管理的CRUD
 * @date 2023/7/10 20:27
 * @version 1.0
 **/
public interface FormManagerService {
    void deleteFormData(FormDataListMessage params, MessageContext messageContext);

    void queryFormDataList(FormDataListMessage params, MessageContext messageContext);
}
