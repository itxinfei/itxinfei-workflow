package com.itxinfei.workflow.process.activiti.handler.form;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.form.FormSubmitData;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.form.service.WorkflowFormModelService;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.form.CreateFormDefinitionMessage;
import com.itxinfei.workflow.message.sender.form.FormSubmitDataMessage;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowProcessFormMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

/**
 * Form_SubmitFormHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 提交数据
 * @date: 2022/12/28 10:10
 */
@Component
public class Form_SubmitFormHandler implements CmdHandler<FormSubmitDataMessage> {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(Form_SubmitFormHandler.class);

    @Autowired
    private WorkflowFormModelService itxinfeiFormModelService;
    @Autowired
    private WorkflowProcessFormMapper itxinfeiProcessFormMapper;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        try{
            FormSubmitData palyload = (FormSubmitData) params.getPalyload();
            itxinfeiFormModelService.submitFormData((FormSubmitDataMessage) params, messageContext);
            // 如果数据保存成功，则把数据同步保存到配置表
            if(messageContext.isSuccess()&& StrUtil.isNotEmpty(palyload.getModelId())){
                String dataId = (String) messageContext.getResult().get("result");
                itxinfeiProcessFormMapper.updateDataIdBy(palyload.getFormId(),dataId,palyload.getModelId());
            }
        }catch (Exception e){
            log.error("提交表单数据失败", e);
            messageContext.addError("msg","服务器处理错误："+e.getMessage());
        }
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.FORM_SUBMIT_DATA.getId();
    }
}
