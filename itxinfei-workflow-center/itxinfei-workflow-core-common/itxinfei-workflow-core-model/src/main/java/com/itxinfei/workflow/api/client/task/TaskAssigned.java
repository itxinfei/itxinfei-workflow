package com.itxinfei.workflow.api.client.task;

import lombok.Data;

/**
 * TaskAssigned
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 任务指派
 * @date: 2022/12/28 10:10
 */
@Data
public class TaskAssigned {

    /**
     * 任务id
     */
    private String taskId;

    /**
     * 指派人
     */
    private String assigned;
}
