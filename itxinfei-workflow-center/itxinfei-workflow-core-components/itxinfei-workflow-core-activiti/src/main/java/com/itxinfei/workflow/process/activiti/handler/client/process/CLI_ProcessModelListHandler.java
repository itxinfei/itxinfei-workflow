package com.itxinfei.workflow.process.activiti.handler.client.process;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.common.dtos.PageResponseResult;
import com.itxinfei.workflow.common.enums.ModelTypeEnum;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessModelMessage;
import com.itxinfei.workflow.message.sys.pojo.ProcessModel;
import com.itxinfei.workflow.process.activiti.mapper.ActReModelMapper;
import com.itxinfei.workflow.process.activiti.pojo.ActReModel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 流程设计查询处理器
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class CLI_ProcessModelListHandler implements CmdHandler<ProcessModelMessage> {
    @Autowired
    private ActReModelMapper actReModelMapper;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        ProcessModel processModel = (ProcessModel) params.getPalyload();
        LambdaQueryWrapper<ActReModel> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ActReModel::getKey,processModel.getType().name());
        wrapper.eq(ActReModel::getTenantId,processModel.getUserAppId());
        if(StrUtil.isNotEmpty(processModel.getCategory())) {
            wrapper.eq(ActReModel::getCategory, processModel.getCategory());
        }
        if(StrUtil.isNotEmpty(processModel.getName())){
            wrapper.like(ActReModel::getName,processModel.getName());
        }
        processModel.checkParam();
        Page<ActReModel> page = Page.of(processModel.getCurrent(),processModel.getPageSize());
        page = actReModelMapper.selectPage(page,wrapper);
        long total = page.getTotal();
        PageResponseResult pageResponseResult = new PageResponseResult(processModel.getCurrent(),processModel.getPageSize(),total);
        // 查询分页数据
        pageResponseResult.setData(page.getRecords());
        messageContext.addResultAndCount("result", pageResponseResult);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.CLI_PROCESS_MODEL_LIST.getId();
    }
}
