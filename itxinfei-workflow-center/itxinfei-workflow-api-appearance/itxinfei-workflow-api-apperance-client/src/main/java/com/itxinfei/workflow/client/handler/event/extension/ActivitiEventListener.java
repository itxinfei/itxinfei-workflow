package com.itxinfei.workflow.client.handler.event.extension;

import com.itxinfei.workflow.common.enums.WorkflowActivitiEventTypeEnum;
import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;

import java.util.List;

/*
 * @author itxinfei（心飞为你飞）
 * @description 监听流程各种事件
 * @date 2023/5/26 15:38
 * @version 1.0
 **/
public interface ActivitiEventListener {

    /**
     * 监听的错误码
     * @return
     */
    List<WorkflowActivitiEventTypeEnum> eventType();

    /**
     * 触发事件
     * @param itxinfeiActivitiEvent  参数
     * @return
     */
    void onEvent(WorkflowActivitiEvent itxinfeiActivitiEvent);

}
