package com.itxinfei.workflow.process.activiti.handler.client.fcategory;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.common.dtos.ResponseResult;
import com.itxinfei.workflow.form.mapper.WorkflowFormCategoryMapper;
import com.itxinfei.workflow.form.pojo.WorkflowFormCategory;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessCategoryMessage;
import com.itxinfei.workflow.message.sys.pojo.ProcessCategory;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowProcessCategoryMapper;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowProcessCategory;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 表单分类列表
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class CLI_FormCategoryListHandler implements CmdHandler<ProcessCategoryMessage> {

    @Autowired
    private WorkflowFormCategoryMapper itxinfeiFormCategoryMapper;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        ProcessCategory processCategory = (ProcessCategory) params.getPalyload();
        LambdaQueryWrapper<WorkflowFormCategory> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(WorkflowFormCategory::getUserAppId,processCategory.getUserAppId());
        wrapper.orderByDesc(WorkflowFormCategory::getOrd);
        messageContext.addResultAndCount("result", ResponseResult.okResult(itxinfeiFormCategoryMapper.selectList(wrapper)));
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.CLI_FORM_CATEGORY_LIST.getId();
    }
}
