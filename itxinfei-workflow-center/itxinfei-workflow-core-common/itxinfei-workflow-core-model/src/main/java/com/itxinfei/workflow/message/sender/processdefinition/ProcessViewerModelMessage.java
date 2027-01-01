package com.itxinfei.workflow.message.sender.processdefinition;

import com.itxinfei.workflow.api.client.processdefinition.ProcessDesignModel;
import com.itxinfei.workflow.api.client.processdefinition.ProcessViewerModel;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * ProcessViewerModelMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 流程预览模式，显示流程状态
 * @date: 2022/12/28 10:10
 */
@Data
public class ProcessViewerModelMessage implements Message<ProcessViewerModel> {

    private String id = HandlerIdClientEnum.PI_GET_INSTANCE_DEV_VIEWER.getId();
    private MessageAuth messageAuth;
    private ProcessViewerModel palyload;
    private MessageConfig messageConfig;

}
