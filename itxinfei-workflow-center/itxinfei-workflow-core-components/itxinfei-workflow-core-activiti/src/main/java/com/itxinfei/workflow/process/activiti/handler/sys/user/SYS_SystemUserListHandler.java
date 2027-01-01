package com.itxinfei.workflow.process.activiti.handler.sys.user;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.WorkflowProcessConstants;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.common.dtos.PageResponseResult;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.CurrentUser;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.SystemUserMessage;
import com.itxinfei.workflow.message.sys.pojo.SystemUser;
import com.itxinfei.workflow.message.sys.pojo.UserApp;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowSystemUserMapper;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowSystemUser;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowUserApp;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 用户列表查询处理器
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_SystemUserListHandler implements CmdHandler<SystemUserMessage> {

    @Autowired
    private WorkflowSystemUserMapper itxinfeiSystemUserMapper;
    @Autowired
    private WorkflowUserAppMapper itxinfeiUserAppMapper;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        SystemUser systemUser = (SystemUser) params.getPalyload();
        LambdaQueryWrapper<WorkflowSystemUser> wrapper = Wrappers.lambdaQuery();
        MessageAuth messageAuth = params.getMessageAuth();
        CurrentUser currentUser = messageAuth.getCurrentUser();
        wrapper.eq(!isAdmin(params),WorkflowSystemUser::getId,currentUser.getUserId());
        wrapper.like(StrUtil.isNotEmpty(systemUser.getUsername()),WorkflowSystemUser::getUsername,systemUser.getUsername());
        wrapper.like(StrUtil.isNotEmpty(systemUser.getName()),WorkflowSystemUser::getName,systemUser.getName());
        wrapper.like(systemUser.getStatus()!=null,WorkflowSystemUser::getStatus,systemUser.getStatus());
        if(systemUser.getCreatedTime()!=null&&systemUser.getCreatedTime().size()==2){
            wrapper.between(WorkflowSystemUser::getCreatedTime,systemUser.getCreatedTime().get(0),systemUser.getCreatedTime().get(1));
        }
        systemUser.checkParam();
        Page<WorkflowSystemUser> page = Page.of(systemUser.getCurrent(),systemUser.getPageSize());
        page = itxinfeiSystemUserMapper.selectPage(page, wrapper);
        PageResponseResult pageResponseResult = new PageResponseResult(page.getCurrent(),page.getSize(),page.getTotal());
        List<SystemUser> collect = page.getRecords().stream().map(item -> {
            SystemUser user = new SystemUser();
            BeanUtils.copyProperties(item, user);
            user.setPassword(null);
            user.setCTime(item.getCreatedTime());
            if (user.getId().equalsIgnoreCase(WorkflowProcessConstants.ADMIN_ID)) {
                user.setAppName("*");
            } else {
                user.setAppName(itxinfeiUserAppMapper.getUserAppNames(user.getId()));
            }
            return user;
        }).collect(Collectors.toList());
        pageResponseResult.setData(collect);
        messageContext.addResultAndCount("result", pageResponseResult);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_SYSTEM_USER_LIST.getId();
    }
}
