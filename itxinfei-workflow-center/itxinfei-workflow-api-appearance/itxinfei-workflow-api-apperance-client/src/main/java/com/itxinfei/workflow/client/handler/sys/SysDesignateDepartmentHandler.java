package com.itxinfei.workflow.client.handler.sys;

import cn.hutool.core.util.ObjectUtil;
import com.itxinfei.workflow.api.server.common.UserInfo;
import com.itxinfei.workflow.client.annocations.WorkflowVariables;
import com.itxinfei.workflow.client.handler.sys.methods.SysDesignateDepartmentMethod;
import com.itxinfei.workflow.client.service.UserInfoService;
import com.itxinfei.workflow.client.variables.VariablesHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


/**
 * AccountingHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 指定部门
 * @date: 2022/12/28 10:10
 */
@WorkflowVariables(key="client.dept",value = "itxinfei_client_dept", description = "指定部门",methodType = SysDesignateDepartmentMethod.class)
@Component
@Slf4j
public class SysDesignateDepartmentHandler implements VariablesHandler {

    @Autowired(required = false)
    private UserInfoService userInfoService;

    @Override
    public List<String> invoke(UserInfo userInfo) {
        log.info("收到来自部门领导审批的消息为：{}", userInfo);

        List<String> names = new ArrayList<>();
        if(ObjectUtil.isNotNull(userInfoService)){
            names = userInfoService.getDesignateDepartment(userInfo);
        }
        return names;
    }
}