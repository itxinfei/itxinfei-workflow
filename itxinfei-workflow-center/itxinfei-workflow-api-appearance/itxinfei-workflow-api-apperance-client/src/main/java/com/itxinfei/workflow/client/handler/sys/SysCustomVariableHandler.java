package com.itxinfei.workflow.client.handler.sys;

import cn.hutool.core.util.ObjectUtil;
import com.itxinfei.workflow.api.server.common.UserInfo;
import com.itxinfei.workflow.client.annocations.WorkflowVariables;
import com.itxinfei.workflow.client.handler.sys.methods.SysCustomVariableMethod;
import com.itxinfei.workflow.client.handler.sys.methods.SysDirectUserMethod;
import com.itxinfei.workflow.client.service.UserInfoService;
import com.itxinfei.workflow.client.variables.VariablesHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * SysCustomVariableHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 自定义变量
 * @date: 2022/12/28 10:10
 */
@WorkflowVariables(key="client.custom.variable",value = "client_custom_variable", description = "自定义变量",methodType = SysCustomVariableMethod.class)
@Component
@Slf4j
public class SysCustomVariableHandler implements VariablesHandler {


    @Override
    public List<String> invoke(UserInfo userInfo) {
        List<String> names = new ArrayList<>();
        return names;
    }
}
