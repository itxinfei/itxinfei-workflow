package com.itxinfei.workflow.client.handler.sys;

import cn.hutool.core.util.ObjectUtil;
import com.itxinfei.workflow.api.server.common.UserInfo;
import com.itxinfei.workflow.client.annocations.WorkflowVariables;
import com.itxinfei.workflow.client.handler.sys.methods.SysDirectDepartmentLaderMethod;
import com.itxinfei.workflow.client.service.UserInfoService;
import com.itxinfei.workflow.client.variables.VariablesHandler;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdServerEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.common.UserInfoMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/**
 * yrdyHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 直属部门领导handler
 * @date: 2022/12/28 10:10
 */
@WorkflowVariables(key="client.departmentLeader",value = "itxinfei_client_departmentLeader", description = "直属部门领导", methodType = SysDirectDepartmentLaderMethod.class)
@Component
@Slf4j
public class SysDirectDepartmentLaderHandler implements VariablesHandler {

    @Autowired(required = false)
    private UserInfoService userInfoService;

    @Override
    public List<String> invoke(UserInfo userInfo) {
        List<String> names = new ArrayList<>();
        if(ObjectUtil.isNotNull(userInfoService)){
            names = userInfoService.getDirectDepartmentLeader(userInfo);
        }
        return names;
    }
}
