package com.itxinfei.workflow.api.client.processdefinition;

import lombok.Data;

/**
 * DeleteProcessDefinition
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 删除流程定义
 * @date: 2022/12/28 10:10
 */
@Data
public class DeleteProcessDefinition {

    /**
     * 流程定义ID
     */
    private String processID;

    /**
     * 是否删除历史数据标志位
     */
    private boolean historyDelFlag;

}
