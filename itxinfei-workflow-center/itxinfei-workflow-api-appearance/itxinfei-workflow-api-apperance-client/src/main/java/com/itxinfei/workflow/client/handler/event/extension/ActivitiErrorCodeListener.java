package com.itxinfei.workflow.client.handler.event.extension;

import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;

import java.util.List;

/*
 * @author itxinfei（心飞为你飞）
 * @description 监听流程抛出的错误码
 * @date 2023/5/26 15:38
 * @version 1.0
 **/
public interface ActivitiErrorCodeListener {

    /**
     * 监听的错误码
     * @return
     */
    List<String> errorCode();

    /**
     * 触发的消息
     * @param itxinfeiActivitiEvent  参数
     * @return
     */
    void onErrorCode(WorkflowActivitiEvent itxinfeiActivitiEvent);

}
