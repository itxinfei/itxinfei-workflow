package com.itxinfei.workflow.process.activiti.handler.client.process;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessInstanceMessage;
import com.itxinfei.workflow.process.activiti.service.ProcessApplyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 删除个人申请
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class CLI_ProcessApplyDeleteHandler implements CmdHandler<ProcessInstanceMessage> {
    @Autowired
    private ProcessApplyService processApplyService;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        processApplyService.deleteProcessApply((ProcessInstanceMessage) params,messageContext);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.CLI_PROCESS_APPLY_DELETE.getId();
    }
}
