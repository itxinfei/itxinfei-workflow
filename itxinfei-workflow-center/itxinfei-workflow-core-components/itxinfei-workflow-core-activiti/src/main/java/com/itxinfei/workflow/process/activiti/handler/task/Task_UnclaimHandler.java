package com.itxinfei.workflow.process.activiti.handler.task;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.task.WorkflowTask;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.task.TaskMessage;
import com.itxinfei.workflow.process.activiti.service.ActivitiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

;

/**
 * UnclaimHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 归还任务
 * @date: 2022/12/28 10:10
 */
@Component
public class Task_UnclaimHandler implements CmdHandler<TaskMessage> {

    @Autowired
    private ActivitiService activitiService;

    /**
     * 拾取任务
     *
     * @param params
     * @param messageContext
     */
    @Override
    public void invoke(Message params, MessageContext messageContext) {
        WorkflowTask palyload = (WorkflowTask) params.getPalyload();
        if(StrUtil.isEmpty( palyload.getOperatorName())){
            palyload.setOperatorName("归还");
        }
        activitiService.unclaimTask((TaskMessage)params,messageContext);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.TASK_UNCLAIM_TASK.getId();
    }
}
