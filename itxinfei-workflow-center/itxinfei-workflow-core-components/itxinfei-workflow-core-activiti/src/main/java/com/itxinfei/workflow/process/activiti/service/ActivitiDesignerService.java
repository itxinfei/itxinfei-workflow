package com.itxinfei.workflow.process.activiti.service;

import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.processdefinition.ProcessDesignModelMessage;

/**
 * 业务模式的实现
 *
 * @author itxinfei（心飞为你飞）
 * @describe: activiti
 * @date: 2022/12/28 10:10
 */
public interface ActivitiDesignerService {

    /**
     * 保存文件
     * @param params
     * @return
     */
    public void saveBis(ProcessDesignModelMessage params, MessageContext messageContext);

    /**
     * 验证文件
     * @param params
     * @return
     */
    public void verification(ProcessDesignModelMessage params, MessageContext messageContext);

    void convertToDev(ProcessDesignModelMessage message, MessageContext messageContext);

    void saveDev(Message<ProcessDesignModelMessage> message, MessageContext messageContext);

    void get(Message<ProcessDesignModelMessage> message, MessageContext messageContext);
}
