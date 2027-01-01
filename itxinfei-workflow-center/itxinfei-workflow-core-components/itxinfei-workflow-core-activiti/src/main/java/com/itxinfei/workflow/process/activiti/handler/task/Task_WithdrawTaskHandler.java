package com.itxinfei.workflow.process.activiti.handler.task;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.task.AnyJumpTask;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.task.AnyJumpTaskMessage;
import com.itxinfei.workflow.process.activiti.service.ActivitiService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Task_JumpTaskHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 撤回
 * @date: 2022/12/28 10:10
 */
@Slf4j
@Component
public class Task_WithdrawTaskHandler implements CmdHandler<AnyJumpTaskMessage> {

    @Autowired
    private ActivitiService activitiService;

    /**
     * 跳转功能实现
     *
     * @param params
     * @param messageContext
     */
    @Override
    public void invoke(Message params, MessageContext messageContext) {
        AnyJumpTask palyload = (AnyJumpTask) params.getPalyload();
        if(StrUtil.isEmpty( palyload.getOperatorName())){
            palyload.setOperatorName("撤回");
        }
        String jumpTaskOrActivityId = palyload.getJumpTaskOrActivityId();
        if("#start".equals(jumpTaskOrActivityId)){
            palyload.setJumpTaskOrActivityId(null);
            activitiService.withdrawTask((AnyJumpTaskMessage) params,messageContext,true);
        }else if("#prev".equals(jumpTaskOrActivityId)){
            palyload.setJumpTaskOrActivityId(null);
            activitiService.withdrawTask((AnyJumpTaskMessage) params,messageContext,false);
        }else{
            activitiService.withdrawTask((AnyJumpTaskMessage) params,messageContext,false);
        }
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.TASK_WITHDRAW_TASK.getId();
    }


}
