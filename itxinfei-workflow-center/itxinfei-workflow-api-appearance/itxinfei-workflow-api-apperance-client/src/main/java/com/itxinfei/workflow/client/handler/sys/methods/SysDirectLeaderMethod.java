package com.itxinfei.workflow.client.handler.sys.methods;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.itxinfei.workflow.api.client.common.MethodType;
import com.itxinfei.workflow.api.client.dto.VariablesGetDTO;
import com.itxinfei.workflow.api.client.dto.VariablesQueryDTO;
import com.itxinfei.workflow.api.client.dto.VariablesResultDTO;
import com.itxinfei.workflow.api.client.dto.VariablesTreeDTO;
import com.itxinfei.workflow.client.service.variables.SysDirectLeaderService;
import com.itxinfei.workflow.client.service.variables.SysDirectUserService;
import com.itxinfei.workflow.common.enums.InputType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.List;

/**
 * SysDirectLeaderMethod
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 直属领导审批
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SysDirectLeaderMethod extends MethodType {

    @Lazy
    @Autowired(required = false)
    private SysDirectLeaderService sysDirectLeaderService;

    @Override
    public String type() {
        return "client.leader";
    }

    @Override
    public String name() {
        return "直属领导审批";
    }

    @Override
    public String description() {
        return "描述";
    }

    @Override
    public InputType inputType() {
        return InputType.NONE;
    }

    @PostConstruct
    public void init() throws Exception {
        try{
            SysDirectLeaderService bean = SpringUtil.getBean(SysDirectLeaderService.class);
            if (ObjectUtil.isNotNull(bean)) {
                sysDirectLeaderService = bean;
                setImpl(true);
            }
        } catch (Exception e){
            log.warn("未初始化{}变量的配置实现",getName());
        }
    }

    @Override
    public List<VariablesResultDTO> get(VariablesGetDTO getDTO) {
        return ObjectUtil.isNull(sysDirectLeaderService)?null:sysDirectLeaderService.get(getDTO);
    }

    @Override
    public List<VariablesResultDTO> query(VariablesQueryDTO queryDTO) {
        return ObjectUtil.isNull(sysDirectLeaderService)?null:sysDirectLeaderService.query(queryDTO);
    }

    @Override
    public List<VariablesResultDTO> tree(VariablesTreeDTO treeDTO) {
        return ObjectUtil.isNull(sysDirectLeaderService)?null:sysDirectLeaderService.tree(treeDTO);
    }
}
