package com.itxinfei.workflow.client.handler.event.extension;

import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;

import java.util.List;

/*
 * @author itxinfei（心飞为你飞）
 * @description 监听流程抛出的信号
 * @date 2023/5/26 15:38
 * @version 1.0
 **/
public interface ActivitiSignalListener {

    /**
     * 监听的信号名称
     * @return
     */
    List<String> signalName();

    /**
     * 触发的信号
     * @param itxinfeiActivitiEvent  参数
     * @return
     */
    void onSignal(WorkflowActivitiEvent itxinfeiActivitiEvent);

}
