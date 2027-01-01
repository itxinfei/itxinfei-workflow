package com.itxinfei.workflow.process.activiti.handler.task;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.form.FormSubmitData;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.form.FormSubmitDataMessage;
import com.itxinfei.workflow.process.activiti.service.ActivitiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Task_DraftHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 暂存预备任务的表单数据
 * @date: 2022/12/28 10:10
 */
@Component
public class Task_SendHandler implements CmdHandler<FormSubmitDataMessage> {

    @Autowired
    private ActivitiService activitiService;

    /**
     * 暂存任务
     *
     * @param params
     * @param messageContext
     */
    @Override
    public void invoke(Message params, MessageContext messageContext) {
        FormSubmitData palyload = (FormSubmitData) params.getPalyload();
        if(StrUtil.isEmpty( palyload.getOperatorName())){
            palyload.setOperatorName("发起");
        }
        activitiService.sendPreProcess((FormSubmitDataMessage)params,messageContext);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.TASK_SEND_TASK.getId();
    }

}
