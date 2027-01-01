package com.itxinfei.workflow.process.activiti.handler.task;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.task.NotificationTask;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.task.NotificationTaskMessage;
import com.itxinfei.workflow.process.activiti.service.ActivitiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


/**
 * 知会某个人
 * @author itxinfei（心飞为你飞）
 * @date: 2022/12/28 10:10
 */
@Component
public class Task_NotificationTaskHandler implements CmdHandler<NotificationTaskMessage> {

    @Autowired
    private ActivitiService activitiService;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        NotificationTaskMessage message = (NotificationTaskMessage) params;
        NotificationTask palyload = message.getPalyload();
        if(StrUtil.isEmpty( palyload.getOperatorName())){
            palyload.setOperatorName("知会");
        }
        activitiService.createNotificationTask((NotificationTaskMessage) params,messageContext);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.TASK_NOTIFICATION_TASK.getId();
    }
}
