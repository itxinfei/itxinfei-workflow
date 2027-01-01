package com.itxinfei.workflow.process.activiti.handler.sys.form;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.common.dtos.PageResponseResult;
import com.itxinfei.workflow.common.enums.ModelTypeEnum;
import com.itxinfei.workflow.form.mapper.WorkflowFormModelMapper;
import com.itxinfei.workflow.form.pojo.WorkflowFormModel;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessModelMessage;
import com.itxinfei.workflow.message.sys.pojo.ProcessModel;
import com.itxinfei.workflow.process.activiti.mapper.ActReModelMapper;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import com.itxinfei.workflow.process.activiti.pojo.ActReModel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 表单设计查询处理器
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_FormModelListHandler implements CmdHandler<ProcessModelMessage> {

    @Autowired
    private WorkflowUserAppMapper itxinfeiUserAppMapper;
    @Autowired
    private WorkflowFormModelMapper itxinfeiFormModelMapper;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        ProcessModel processModel = (ProcessModel) params.getPalyload();

        LambdaQueryWrapper<WorkflowFormModel> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(WorkflowFormModel::getTenantId,processModel.getUserAppId());
        if(StrUtil.isNotEmpty(processModel.getCategory())) {
            wrapper.eq(WorkflowFormModel::getCategory, processModel.getCategory());
        }
        boolean canQuery = isAdmin(params);
        if(!canQuery){
            List<String> userAppIdsList = itxinfeiUserAppMapper.getUserAppIdsList(params.getMessageAuth().getCurrentUser().getUserId());
            canQuery = userAppIdsList.contains(processModel.getUserAppId());
        }
        if(!canQuery){
            messageContext.addError("msg","无权限操作");
            return;
        }
        if(StrUtil.isNotEmpty(processModel.getName())){
            wrapper.like(WorkflowFormModel::getName,processModel.getName());
        }
        processModel.checkParam();
        Page<WorkflowFormModel> page = Page.of(processModel.getCurrent(),processModel.getPageSize());
        page = itxinfeiFormModelMapper.selectPage(page,wrapper);
        long total = page.getTotal();
        PageResponseResult pageResponseResult = new PageResponseResult(processModel.getCurrent(),processModel.getPageSize(),total);
        // 查询分页数据
        pageResponseResult.setData(page.getRecords());
        messageContext.addResultAndCount("result", pageResponseResult);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_FORM_MODEL_LIST.getId();
    }
}
