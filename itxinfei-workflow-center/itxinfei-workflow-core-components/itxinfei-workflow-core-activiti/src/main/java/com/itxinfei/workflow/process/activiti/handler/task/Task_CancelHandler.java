package com.itxinfei.workflow.process.activiti.handler.task;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.task.CancelTask;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.task.CancelTaskMessage;
import com.itxinfei.workflow.process.activiti.service.ActivitiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * CancelHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 取消流程
 * @date: 2022/12/28 10:10
 */
@Component
public class Task_CancelHandler implements CmdHandler<CancelTaskMessage> {

    @Autowired
    private ActivitiService activitiService;

    /**
     * 取消任务
     *
     * @param params
     * @param messageContext
     */
    @Override
    public void invoke(Message params, MessageContext messageContext) {
        CancelTask palyload = (CancelTask) params.getPalyload();
        if (StrUtil.isEmpty(palyload.getOperatorName())) {
            palyload.setOperatorName("取消");
        }
        activitiService.cancelTask((CancelTaskMessage) params, messageContext);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.TASK_CANCEl_TASK.getId();
    }
}
