package com.itxinfei.workflow.process.activiti.service;

import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessInstanceMessage;
import com.itxinfei.workflow.message.sys.pojo.ProcessInstance;

/*
 * @author itxinfei（心飞为你飞）
 * @description 流程实例服务类
 * @date 2023/6/30 20:49
 * @version 1.0
 **/
public interface ProcessInstanceService {

    /**
     * 查询数据列表
     * @param message
     * @param messageContext
     */
    public void listProcessInstance(ProcessInstanceMessage message, MessageContext messageContext);

    void deleteProcessInstance(ProcessInstanceMessage params, MessageContext messageContext);

    public void deleteHiProcessInstance(MessageContext messageContext, ProcessInstance palyload);
}
