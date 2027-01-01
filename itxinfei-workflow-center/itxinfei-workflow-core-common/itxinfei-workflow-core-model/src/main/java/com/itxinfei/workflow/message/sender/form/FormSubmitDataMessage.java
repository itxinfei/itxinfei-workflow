package com.itxinfei.workflow.message.sender.form;

import com.itxinfei.workflow.api.client.form.FormPublish;
import com.itxinfei.workflow.api.client.form.FormSubmitData;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * FormSubmitDataMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 表单提交数据
 * @date: 2022/12/28 10:10
 */
@Data
public class FormSubmitDataMessage implements Message<FormSubmitData> {
    private String id = HandlerIdClientEnum.FORM_SUBMIT_DATA.getId();
    private MessageAuth messageAuth;
    private FormSubmitData palyload;
    private MessageConfig messageConfig;
}
