package com.itxinfei.workflow.client.handler.event.extension;

import com.itxinfei.workflow.event.pojo.WorkflowActivitiEvent;

import java.util.Map;

/*
 * @author itxinfei（心飞为你飞）
 * @description 执行JavaClass/Bean的接口
 * @date 2023/5/26 15:38
 * @version 1.0
 **/
public interface ActivitiClassListener {

    /**
     * 返回的map将作为全局变量
     * @param itxinfeiActivitiEvent  参数
     * @return
     */
    Map<String,String> onEvent(WorkflowActivitiEvent itxinfeiActivitiEvent);

}
