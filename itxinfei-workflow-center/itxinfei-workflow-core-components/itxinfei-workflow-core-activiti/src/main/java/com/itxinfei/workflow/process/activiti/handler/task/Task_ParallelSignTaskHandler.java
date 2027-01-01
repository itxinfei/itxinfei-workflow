package com.itxinfei.workflow.process.activiti.handler.task;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.task.AddExecutionTask;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.task.AddExecutionTaskMessage;
import com.itxinfei.workflow.process.activiti.service.ActivitiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Task_ParallelSignTaskHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 并行加签任务
 * @date: 2022/12/28 10:10
 */
@Component
public class Task_ParallelSignTaskHandler implements CmdHandler<AddExecutionTaskMessage> {

    @Autowired
    private ActivitiService activitiService;

    /**
     * 并行加签任务
     *
     * @param params
     * @param messageContext
     */
    @Override
    public void invoke(Message params, MessageContext messageContext) {
        AddExecutionTask palyload = (AddExecutionTask) params.getPalyload();
        if (StrUtil.isEmpty(palyload.getOperatorName())) {
            palyload.setOperatorName("加签");
        }
        activitiService.doParallelSignTask((AddExecutionTaskMessage) params, messageContext);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.TASK_PARALLEL_SIGN_TASK.getId();
    }
}
