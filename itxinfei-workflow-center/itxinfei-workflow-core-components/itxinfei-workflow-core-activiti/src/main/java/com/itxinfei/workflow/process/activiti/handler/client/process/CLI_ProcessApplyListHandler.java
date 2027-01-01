package com.itxinfei.workflow.process.activiti.handler.client.process;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.common.dtos.PageResponseResult;
import com.itxinfei.workflow.common.enums.ModelTypeEnum;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessInstanceMessage;
import com.itxinfei.workflow.message.sys.ProcessModelMessage;
import com.itxinfei.workflow.message.sys.pojo.ProcessModel;
import com.itxinfei.workflow.process.activiti.mapper.ActReModelMapper;
import com.itxinfei.workflow.process.activiti.pojo.ActReModel;
import com.itxinfei.workflow.process.activiti.service.ProcessApplyService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 申请人的流程查询
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class CLI_ProcessApplyListHandler implements CmdHandler<ProcessInstanceMessage> {
    @Autowired
    private ProcessApplyService processApplyService;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        processApplyService.listProcessApply((ProcessInstanceMessage) params,messageContext);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.CLI_PROCESS_APPLY_LIST.getId();
    }
}
