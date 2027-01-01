package com.itxinfei.workflow.client.handler.sys.methods;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.itxinfei.workflow.api.client.common.MethodType;
import com.itxinfei.workflow.api.client.dto.VariablesGetDTO;
import com.itxinfei.workflow.api.client.dto.VariablesQueryDTO;
import com.itxinfei.workflow.api.client.dto.VariablesResultDTO;
import com.itxinfei.workflow.api.client.dto.VariablesTreeDTO;
import com.itxinfei.workflow.client.service.variables.SysDesignateRoleService;
import com.itxinfei.workflow.client.service.variables.SysDirectDepartmentLaderService;
import com.itxinfei.workflow.common.enums.InputType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.List;

/**
 * SysDesignateRoleMethod
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 指定角色
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SysDesignateRoleMethod extends MethodType {

    @Autowired(required = false)
    @Lazy
    private SysDesignateRoleService roleService;

    @PostConstruct
    public void init() throws Exception {
        try {
            SysDesignateRoleService bean = SpringUtil.getBean(SysDesignateRoleService.class);
            if (ObjectUtil.isNotNull(bean)) {
                roleService = bean;
                setImpl(true);
            }
        }catch (Exception e){
            log.warn("未初始化{}变量的配置实现",getName());
        }
    }


    @Override
    public String type() {
        return "client.role";
    }

    @Override
    public String name() {
        return "指定角色";
    }

    @Override
    public String description() {
        return "系统内置指定角色";
    }

    @Override
    public InputType inputType() {
        return InputType.TREEQUERY;
    }

    @Override
    public List<VariablesResultDTO> get(VariablesGetDTO getDTO) {
        return ObjectUtil.isNull(roleService)?null:roleService.get(getDTO);
    }

    @Override
    public List<VariablesResultDTO> query(VariablesQueryDTO queryDTO) {
        return ObjectUtil.isNull(roleService)?null:roleService.query(queryDTO);
    }

    @Override
    public List<VariablesResultDTO> tree(VariablesTreeDTO treeDTO) {
        return ObjectUtil.isNull(roleService)?null:roleService.tree(treeDTO);
    }
}
