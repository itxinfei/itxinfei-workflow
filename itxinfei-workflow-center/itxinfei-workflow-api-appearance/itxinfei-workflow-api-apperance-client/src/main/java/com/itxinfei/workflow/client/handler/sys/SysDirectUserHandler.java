package com.itxinfei.workflow.client.handler.sys;

import cn.hutool.core.util.ObjectUtil;
import com.itxinfei.workflow.api.server.common.UserInfo;
import com.itxinfei.workflow.client.annocations.WorkflowVariables;
import com.itxinfei.workflow.client.handler.sys.methods.SysDirectLeaderMethod;
import com.itxinfei.workflow.client.handler.sys.methods.SysDirectUserMethod;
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
 * @describe: 指定用户handler
 * @date: 2022/12/28 10:10
 */
@WorkflowVariables(key="client.directUser",value = "itxinfei_client_user", description = "指定用户",methodType = SysDirectUserMethod.class)
@Component
@Slf4j
public class SysDirectUserHandler implements VariablesHandler {

    @Autowired(required = false)
    private UserInfoService userInfoService;

    @Override
    public List<String> invoke(UserInfo userInfo) {
        List<String> names = new ArrayList<>();
        if(ObjectUtil.isNotNull(userInfoService)){
            names = userInfoService.getDirectUser(userInfo);
        }
        return names;
    }
}
