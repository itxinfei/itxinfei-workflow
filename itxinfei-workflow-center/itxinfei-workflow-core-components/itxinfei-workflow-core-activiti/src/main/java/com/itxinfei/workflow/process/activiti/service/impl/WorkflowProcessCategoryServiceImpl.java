package com.itxinfei.workflow.process.activiti.service.impl;

import com.itxinfei.workflow.process.activiti.service.WorkflowProcessCategoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/*
 * @author itxinfei（心飞为你飞）
 * @description 分类管理
 * @date 2023/6/25 8:52
 * @version 1.0
 **/
@Service
@Transactional
public class WorkflowProcessCategoryServiceImpl implements WorkflowProcessCategoryService {

    private static final String DEFAULT_CATEGORY[] = {""};

    @Override
    public void insertDefaultCategory(String userAppId) {

    }
}
