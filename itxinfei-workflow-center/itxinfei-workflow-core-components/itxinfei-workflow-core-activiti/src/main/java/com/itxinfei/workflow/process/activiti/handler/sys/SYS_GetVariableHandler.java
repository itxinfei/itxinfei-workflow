package com.itxinfei.workflow.process.activiti.handler.sys;

import com.itxinfei.workflow.api.client.common.WorkflowVariable;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.common.VariableMessage;
import com.itxinfei.workflow.process.activiti.variables.SysVariableManager;
import org.activiti.engine.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

;

/**
 * SYS_UELVariableHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 系统的UEL表达式变量处理器
 * @date: 2022/12/28 10:10
 */
@Component
public class SYS_GetVariableHandler implements CmdHandler {

    @Autowired
    private TaskService taskService;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        messageContext.addResultAndCount("result",SysVariableManager.getTenantVariable(params.getMessageAuth().getTenant()));
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_GET_VARIABLE.getId();
    }
}
