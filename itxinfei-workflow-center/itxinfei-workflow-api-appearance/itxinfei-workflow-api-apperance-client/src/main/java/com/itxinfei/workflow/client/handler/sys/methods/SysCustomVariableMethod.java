package com.itxinfei.workflow.client.handler.sys.methods;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.itxinfei.workflow.api.client.common.MethodType;
import com.itxinfei.workflow.api.client.dto.VariablesGetDTO;
import com.itxinfei.workflow.api.client.dto.VariablesQueryDTO;
import com.itxinfei.workflow.api.client.dto.VariablesResultDTO;
import com.itxinfei.workflow.api.client.dto.VariablesTreeDTO;
import com.itxinfei.workflow.client.service.variables.SysDesignateDepartmentService;
import com.itxinfei.workflow.client.service.variables.SysDirectLeaderService;
import com.itxinfei.workflow.common.enums.InputType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

/**
 * SysCustomVariableMethod
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 自定义变量
 * @date: 2022/12/28 10:10
 */
@Component
public class SysCustomVariableMethod extends MethodType {

    @Override
    public String type() {
        return "client.custom.variable";
    }

    @Override
    public String name() {
        return "自定义变量";
    }

    @Override
    public String description() {
        return "描述";
    }

    @PostConstruct
    public void init() throws Exception {
        setImpl(true);
    }

    @Override
    public InputType inputType() {
        return InputType.INPUT;
    }

    @Override
    public List<VariablesResultDTO> get(VariablesGetDTO getDTO) {
        return new ArrayList<>();
    }

    @Override
    public List<VariablesResultDTO> query(VariablesQueryDTO queryDTO) {
        return new ArrayList<>();
    }

    @Override
    public List<VariablesResultDTO> tree(VariablesTreeDTO treeDTO) {
        return new ArrayList<>();
    }
}
