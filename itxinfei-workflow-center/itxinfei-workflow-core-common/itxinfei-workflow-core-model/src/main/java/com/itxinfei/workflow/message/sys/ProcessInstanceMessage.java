package com.itxinfei.workflow.message.sys;

import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import com.itxinfei.workflow.message.sys.pojo.ProcessCategory;
import com.itxinfei.workflow.message.sys.pojo.ProcessInstance;
import lombok.Data;

/**
 *
 * @author itxinfei（心飞为你飞）
 * @date: 2022/12/28 10:10
 */
@Data
public class ProcessInstanceMessage implements Message<ProcessInstance> {
    private String id;
    private MessageAuth messageAuth;
    private ProcessInstance palyload;
    private MessageConfig messageConfig;
}
