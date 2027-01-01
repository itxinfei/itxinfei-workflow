package com.itxinfei.workflow.api.client.task;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Map;

/**
 * WorkflowTask
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 任务
 * @date: 2022/12/28 10:10
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkflowTask {

    /**
     * 认领、归还、催办等操作
     */
    private String operatorName="";

    private String taskId;

    private String processInstanceId;

    private Map<String,Object> variables;
}
