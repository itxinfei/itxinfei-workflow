package com.itxinfei.workflow.message.sender.processdefinition;

import com.itxinfei.workflow.api.client.processdefinition.ProcessDesignModel;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * ProcessDesignModelMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 流程定义上传消息
 * @date: 2022/12/28 10:10
 */
@Data
public class ProcessDesignModelMessage implements Message<ProcessDesignModel> {

    private String id = HandlerIdClientEnum.PD_FLOW_M_SAVE_MODEL_FOR_DEV.getId();
    private MessageAuth messageAuth;
    private ProcessDesignModel palyload;
    private MessageConfig messageConfig;

}
