package com.itxinfei.workflow.process.activiti.handler.sys;

import com.itxinfei.workflow.api.client.common.VariableMethod;
import com.itxinfei.workflow.api.client.dto.VariablesResultDTO;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.common.VariableMethodMessage;
import com.itxinfei.workflow.server.template.WorkflowServerApperanceTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * SYS_BisVariableFromClientHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 服务端获取客户端变量的方法
 * @date: 2022/12/28 10:10
 */
@Component
public class SYS_BisVariableFromClientHandler implements CmdHandler<VariableMethodMessage> {

    @Autowired
    private WorkflowServerApperanceTemplate itxinfeiServerApperanceTemplate;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        VariableMethod palyload = (VariableMethod) params.getPalyload();
        //TODO 这里提交测试的时候需要重新修改 商户ID 需要从playLoad中获取
//        List<VariablesResultDTO> res = itxinfeiServerApperanceTemplate.getClientVariablesMethod(palyload.getTenantId(), palyload);
        List<Map> res = itxinfeiServerApperanceTemplate.getClientVariablesMethod(params.getMessageAuth().getTenant(), palyload);
        messageContext.addResultAndCount("result", res);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SERVER_VARIABLES_METHOD.getId();
    }
}
