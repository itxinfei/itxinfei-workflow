package com.itxinfei.workflow.process.activiti.handler.task;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.task.RejectTask;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.task.RejectTaskMessage;
import com.itxinfei.workflow.process.activiti.service.ActivitiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Task_RejectTaskHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 不同意任务
 * @date: 2022/12/28 10:10
 */
@Component
public class Task_RejectTaskHandler implements CmdHandler<RejectTaskMessage> {

    @Autowired
    private ActivitiService activitiService;

    /**
     * 不同意任务
     *
     * @param params
     * @param messageContext
     */
    @Override
    public void invoke(Message params, MessageContext messageContext) {
        RejectTask payload = (RejectTask) params.getPalyload();
        if(StrUtil.isEmpty( payload.getOperatorName())){
            payload.setOperatorName("不同意");
        }
        activitiService.rejectTask((RejectTaskMessage)params,messageContext);

    }

    /**
     * 获取id
     *
     * @return
     */
    @Override
    public String getId() {
        return HandlerIdClientEnum.TASK_REJECT_TASK.getId();
    }
}
