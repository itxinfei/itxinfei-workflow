package com.itxinfei.workflow.process.activiti.handler.task;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.task.DelegateTask;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.task.DelegateTaskMessage;
import com.itxinfei.workflow.process.activiti.service.ActivitiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Task_DelegateTaskHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 交办任务
 * @date: 2022/12/28 10:10
 */
@Component
public class Task_DelegateTaskHandler implements CmdHandler<DelegateTaskMessage> {

    @Autowired
    private ActivitiService activitiService;

    /**
     * 交办任务
      * @param params
     * @param messageContext
     */
    @Override
    public void invoke(Message params, MessageContext messageContext) {
        DelegateTask delegateTask = (DelegateTask) params.getPalyload();
        if(StrUtil.isEmpty( delegateTask.getOperatorName())){
            delegateTask.setOperatorName("委派");
        }
        activitiService.delegateTask((DelegateTaskMessage)params,messageContext);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.TASK_DELEGATE_TASK.getId();
    }
}
