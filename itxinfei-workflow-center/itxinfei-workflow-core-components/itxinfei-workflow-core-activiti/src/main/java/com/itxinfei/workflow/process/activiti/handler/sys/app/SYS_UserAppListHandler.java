package com.itxinfei.workflow.process.activiti.handler.sys.app;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.WorkflowProcessConstants;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.common.dtos.PageResponseResult;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.CurrentUser;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.UserAppMessage;
import com.itxinfei.workflow.message.sys.pojo.UserApp;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowUserApp;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


/**
 * SYS_UserAppListHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 用户应用列表查询处理器
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_UserAppListHandler implements CmdHandler<UserAppMessage> {

    @Autowired
    private WorkflowUserAppMapper itxinfeiUserAppMapper;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        UserApp userApp = (UserApp) params.getPalyload();
        LambdaQueryWrapper<WorkflowUserApp> wrapper = Wrappers.lambdaQuery();
        MessageAuth messageAuth = params.getMessageAuth();
        CurrentUser currentUser = messageAuth.getCurrentUser();
        wrapper.eq(!isAdmin(params),WorkflowUserApp::getUserId,currentUser.getUserId());
        wrapper.like(StrUtil.isNotEmpty(userApp.getAppName()),WorkflowUserApp::getAppName,userApp.getAppName());
        wrapper.like(StrUtil.isNotEmpty(userApp.getAppId()),WorkflowUserApp::getAppId,userApp.getAppId());
        wrapper.like(userApp.getStatus()!=null,WorkflowUserApp::getStatus,userApp.getStatus());
        if(userApp.getUpdatedTime()!=null&&userApp.getUpdatedTime().size()==2){
            wrapper.between(WorkflowUserApp::getUpdatedTime,userApp.getUpdatedTime().get(0),userApp.getUpdatedTime().get(1));
        }
        if(userApp.getCreatedTime()!=null&&userApp.getCreatedTime().size()==2){
            wrapper.between(WorkflowUserApp::getCreatedTime,userApp.getCreatedTime().get(0),userApp.getCreatedTime().get(1));
        }
        userApp.checkParam();
        Page<WorkflowUserApp> page = Page.of(userApp.getCurrent(),userApp.getPageSize());
        page = itxinfeiUserAppMapper.selectPage(page, wrapper);
        PageResponseResult pageResponseResult = new PageResponseResult(page.getCurrent(),page.getSize(),page.getTotal());
        pageResponseResult.setData(page.getRecords());
        messageContext.addResultAndCount("result", pageResponseResult);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_USER_APP_LIST.getId();
    }
}
