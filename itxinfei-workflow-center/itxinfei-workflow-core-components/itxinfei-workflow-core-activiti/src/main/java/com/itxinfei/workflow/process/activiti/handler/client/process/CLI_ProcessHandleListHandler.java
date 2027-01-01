package com.itxinfei.workflow.process.activiti.handler.client.process;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessInstanceMessage;
import com.itxinfei.workflow.process.activiti.service.ProcessApplyService;
import com.itxinfei.workflow.process.activiti.service.ProcessHandleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 办理流程查询
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class CLI_ProcessHandleListHandler implements CmdHandler<ProcessInstanceMessage> {
    @Autowired
    private ProcessHandleService processHandleService;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        processHandleService.listProcessHandle((ProcessInstanceMessage) params,messageContext);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.CLI_PROCESS_HANDLE_LIST.getId();
    }
}
