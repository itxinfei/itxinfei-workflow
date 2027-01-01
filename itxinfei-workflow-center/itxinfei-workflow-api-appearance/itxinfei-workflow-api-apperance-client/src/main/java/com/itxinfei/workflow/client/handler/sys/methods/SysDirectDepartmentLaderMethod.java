package com.itxinfei.workflow.client.handler.sys.methods;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.itxinfei.workflow.api.client.common.MethodType;
import com.itxinfei.workflow.api.client.dto.VariablesGetDTO;
import com.itxinfei.workflow.api.client.dto.VariablesQueryDTO;
import com.itxinfei.workflow.api.client.dto.VariablesResultDTO;
import com.itxinfei.workflow.api.client.dto.VariablesTreeDTO;
import com.itxinfei.workflow.client.service.variables.SysDirectDepartmentLaderService;
import com.itxinfei.workflow.client.service.variables.SysDirectLeaderService;
import com.itxinfei.workflow.common.enums.InputType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.List;

/**
 * SysDirectDepartmentLaderMethod
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 直属部门领导
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SysDirectDepartmentLaderMethod extends MethodType {

    @Autowired(required = false)
    @Lazy
    private SysDirectDepartmentLaderService sysDirectDepartmentLaderService;

    @PostConstruct
    public void init() throws Exception {
        try{
            SysDirectDepartmentLaderService bean = SpringUtil.getBean(SysDirectDepartmentLaderService.class);
            if (ObjectUtil.isNotNull(bean)) {
                sysDirectDepartmentLaderService = bean;
                setImpl(true);
            }
        } catch (Exception e){
            log.warn("未初始化{}变量的配置实现",getName());
        }
    }

    @Override
    public String type() {
        return "client.departmentLeader";
    }

    @Override
    public String name() {
        return "直属部门领导";
    }

    @Override
    public String description() {
        return "系统内置的直属部门领导";
    }

    @Override
    public InputType inputType() {
        return InputType.NONE;
    }

    @Override
    public List<VariablesResultDTO> get(VariablesGetDTO getDTO) {
        return ObjectUtil.isNull(sysDirectDepartmentLaderService)?null:sysDirectDepartmentLaderService.get(getDTO);
    }

    @Override
    public List<VariablesResultDTO> query(VariablesQueryDTO queryDTO) {
        return ObjectUtil.isNull(sysDirectDepartmentLaderService)?null:sysDirectDepartmentLaderService.query(queryDTO);
    }

    @Override
    public List<VariablesResultDTO> tree(VariablesTreeDTO treeDTO) {
        return ObjectUtil.isNull(sysDirectDepartmentLaderService)?null:sysDirectDepartmentLaderService.tree(treeDTO);
    }
}
