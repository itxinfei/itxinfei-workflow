package com.itxinfei.workflow.process.activiti.service;

import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessInstanceMessage;

/*
 * @author itxinfei（心飞为你飞）
 * @description 流程办理服务类
 * @date 2023/6/30 20:49
 * @version 1.0
 **/
public interface ProcessHandleService {

    /**
     * 查询申请人的待办、已办
     * @param message
     * @param messageContext
     */
    public void listProcessHandle(ProcessInstanceMessage message, MessageContext messageContext);

}
