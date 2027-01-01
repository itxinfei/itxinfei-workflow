package com.itxinfei.workflow.process.activiti.handler.sys;

import cn.hutool.core.util.ObjectUtil;
import com.itxinfei.workflow.api.client.common.WorkflowVariableServer;
import com.itxinfei.workflow.api.client.common.MethodTypeServer;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.common.VariableMessage;
import com.itxinfei.workflow.process.activiti.variables.SysVariableManager;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;


/**
 * SYS_UELVariableHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 系统的UEL表达式变量处理器
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_UELVariableHandler implements CmdHandler<VariableMessage> {

    @Autowired
    private TaskService taskService;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        List<WorkflowVariableServer> result = new ArrayList<>();
        List<JSONObject> itxinfeiVariableList = (List<JSONObject>) params.getPalyload();
        for (JSONObject index : itxinfeiVariableList) {
            WorkflowVariableServer itxinfeiVariable = new WorkflowVariableServer(index.getString("key"), index.getString("value"), index.getString("description"), index.getInteger("maxSize"), index.getObject("assignType", List.class));
            MethodTypeServer methodType = index.getObject("methodType", MethodTypeServer.class);
            if (ObjectUtil.isNotNull(methodType)) {
                itxinfeiVariable.setMethodType(methodType);
            } else {
                continue;
            }
            result.add(itxinfeiVariable);
        }
        SysVariableManager.cleanAndSetVariable(params.getMessageAuth().getTenant(), result);
        List<WorkflowVariableServer> tenantVariable = SysVariableManager.getTenantVariable(params.getMessageAuth().getTenant());
        log.info("收到客户端同步的变量列表:{}", tenantVariable);
        messageContext.setResult(new ConcurrentHashMap<>() {
            {
                put("flag", true);
            }
        });
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_VARIABLE.getId();
    }
}