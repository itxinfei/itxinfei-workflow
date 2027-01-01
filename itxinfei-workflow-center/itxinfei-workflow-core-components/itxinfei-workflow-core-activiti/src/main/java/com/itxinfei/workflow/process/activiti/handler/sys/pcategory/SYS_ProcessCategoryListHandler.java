package com.itxinfei.workflow.process.activiti.handler.sys.pcategory;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.common.dtos.ResponseResult;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessCategoryMessage;
import com.itxinfei.workflow.message.sys.pojo.ProcessCategory;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowProcessCategoryMapper;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowProcessCategory;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.RepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 流程分类列表
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_ProcessCategoryListHandler implements CmdHandler<ProcessCategoryMessage> {

    @Autowired
    private WorkflowProcessCategoryMapper itxinfeiProcessCategoryMapper;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        ProcessCategory processCategory = (ProcessCategory) params.getPalyload();
        LambdaQueryWrapper<WorkflowProcessCategory> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(WorkflowProcessCategory::getUserAppId,processCategory.getUserAppId());
        wrapper.orderByDesc(WorkflowProcessCategory::getOrd);
        messageContext.addResultAndCount("result", ResponseResult.okResult(itxinfeiProcessCategoryMapper.selectList(wrapper)));
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_PROCESSS_CATEGORY_LIST.getId();
    }
}
