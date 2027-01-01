package com.itxinfei.workflow.message.sender.processdefinition;

import com.itxinfei.workflow.api.client.processdefinition.DeleteProcessDefinition;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * DeleteDeployment
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 删除流程定义
 * @date: 2022/12/28 10:10
 */
@Data
public class DeleteProcessDefinitionMessage implements Message<DeleteProcessDefinition> {
    private String id;
    private MessageAuth messageAuth;
    private DeleteProcessDefinition palyload;
    private MessageConfig messageConfig;
}
