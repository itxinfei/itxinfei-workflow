package com.itxinfei.workflow.client.handler.custom;

import cn.hutool.core.util.ObjectUtil;
import com.itxinfei.workflow.api.server.common.UserInfo;
import com.itxinfei.workflow.client.manager.WorkflowVariableHandlerManager;
import com.itxinfei.workflow.client.variables.VariablesHandler;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.common.UserInfoMessage;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/**
 * CustomVariablesHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 用户自定义变量handler
 * @date: 2022/12/28 10:10
 */
@Component
public class CustomVariablesHandler implements CmdHandler<UserInfoMessage> {



    @Override
    public void invoke(Message params, MessageContext messageContext) {
        UserInfo palyload = (UserInfo) params.getPalyload();
        String currentNodeVariable = palyload.getCurrentNodeVariable();
        VariablesHandler spelHandler = WorkflowVariableHandlerManager.getVariableHandler(currentNodeVariable);
        if (ObjectUtil.isNotNull(spelHandler)) {
            List<String> list = spelHandler.invoke(palyload);
            messageContext.setResult(new ConcurrentHashMap<>() {
                {
                    put("list", list);
                }
            });
        }
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.CUSTOM_VARIABLES.getId();
    }
}