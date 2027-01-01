package com.itxinfei.workflow.message.sender.form;

import com.itxinfei.workflow.api.client.form.FormDataList;
import com.itxinfei.workflow.api.client.form.FormSubmitData;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 表单列表数据
 * @date: 2022/12/28 10:10
 */
@Data
public class FormDataListMessage implements Message<FormDataList> {
    private String id = HandlerIdClientEnum.FORM_SUBMIT_DATA.getId();
    private MessageAuth messageAuth;
    private FormDataList palyload;
    private MessageConfig messageConfig;
}
