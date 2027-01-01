package com.itxinfei.workflow.process.activiti.handler.sys.process.instance;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessInstanceMessage;
import com.itxinfei.workflow.message.sys.pojo.ProcessInstance;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import com.itxinfei.workflow.process.activiti.service.ProcessApplyService;
import com.itxinfei.workflow.process.activiti.service.ProcessInstanceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 删除流程实例
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_ProcessInstanceDeleteHandler implements CmdHandler<ProcessInstanceMessage> {
    @Autowired
    private WorkflowUserAppMapper itxinfeiUserAppMapper;
    @Autowired
    private ProcessInstanceService processInstanceService;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        ProcessInstance palyload = (ProcessInstance)params.getPalyload();
        boolean canQuery = isAdmin(params);
        if(!canQuery){
            List<String> userAppIdsList = itxinfeiUserAppMapper.getUserAppIdsList(params.getMessageAuth().getCurrentUser().getUserId());
            canQuery = userAppIdsList.contains(palyload.getTenantId());
        }
        if(canQuery) {
            processInstanceService.deleteProcessInstance((ProcessInstanceMessage) params,messageContext);
        }else{
            messageContext.addError("msg","无权限操作");
        }
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_PROCESS_INSTANCE_DELETE.getId();
    }
}
