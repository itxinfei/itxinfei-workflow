package com.itxinfei.workflow.client.handler.sys;

import cn.hutool.core.util.ObjectUtil;
import com.itxinfei.workflow.api.server.common.UserInfo;
import com.itxinfei.workflow.client.annocations.WorkflowVariables;
import com.itxinfei.workflow.client.handler.sys.methods.SysDesignateRoleMethod;
import com.itxinfei.workflow.client.service.UserInfoService;
import com.itxinfei.workflow.client.variables.VariablesHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * yrdyHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 指定角色handler
 * @date: 2022/12/28 10:10
 */
@WorkflowVariables(key = "client.role", value = "itxinfei_client_role", description = "指定角色", methodType = SysDesignateRoleMethod.class)
@Component
@Slf4j
public class SysDesignateRoleHandler implements VariablesHandler {

    @Autowired(required = false)
    private UserInfoService userInfoService;

    @Override
    public List<String> invoke(UserInfo userInfo) {
        List<String> names = new ArrayList<>();
        if (ObjectUtil.isNotNull(userInfoService)) {
            names = userInfoService.getDesignatedRole(userInfo);
        }
        return names;
    }
}
