package com.itxinfei.workflow.process.activiti.dto.scaffold;

import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import com.itxinfei.workflow.message.sys.pojo.ProcessModel;
import lombok.Data;

/**
 *
 * @author itxinfei（心飞为你飞）
 * @date: 2022/12/28 10:10
 */
@Data
public class ScaffoldMessage implements Message<ScaffoldDto> {
    private String id;
    private MessageAuth messageAuth;
    private ScaffoldDto palyload;
    private MessageConfig messageConfig;
}
