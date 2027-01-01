package com.itxinfei.workflow.form.validate.impl;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.form.ArgsValidated;
import com.itxinfei.workflow.form.mapper.WorkflowFormModelMapper;
import com.itxinfei.workflow.form.mapper.WorkflowFormTableFieldsMapper;
import com.itxinfei.workflow.form.mapper.WorkflowFormTablesMapper;
import com.itxinfei.workflow.form.mapper.drive.DatabaseDriver;
import com.itxinfei.workflow.form.pojo.WorkflowFormModel;
import com.itxinfei.workflow.form.pojo.WorkflowFormTableFields;
import com.itxinfei.workflow.form.pojo.WorkflowFormTables;
import com.itxinfei.workflow.form.service.WorkflowFormModelService;
import com.itxinfei.workflow.form.validate.ArgValidate;
import com.itxinfei.workflow.form.validate.FeedbackType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * DataOlnyValidate
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 数据唯一性校验
 * @date: 2022/12/28 10:10
 */
@Component
public class DataOlnyValidate implements ArgValidate {
    @Autowired
    WorkflowFormModelMapper itxinfeiFormModelMapper;
    @Autowired
    WorkflowFormTableFieldsMapper itxinfeiFormTableFieldsMapper;
    @Autowired
    WorkflowFormTablesMapper itxinfeiFormTablesMapper;
    @Autowired
    DatabaseDriver databaseDriver;

    @Autowired
    WorkflowFormModelService itxinfeiFormModelService;

    @Override
    public boolean validate(ArgsValidated palyload) {
        WorkflowFormModel itxinfeiFormModel = itxinfeiFormModelMapper.selectById(palyload.getModelId());
        if(itxinfeiFormModel!=null){
            List<WorkflowFormTableFields> fields = itxinfeiFormTableFieldsMapper.listByModelId(itxinfeiFormModel.getId());
            WorkflowFormTableFields itxinfeiFormTableFields = itxinfeiFormModelService.findWorkflowFormTableFields(fields, palyload.getFiledId());
            if(itxinfeiFormTableFields!=null){
                WorkflowFormTables itxinfeiFormTables = itxinfeiFormTablesMapper.selectById(itxinfeiFormTableFields.getTableId());
                if(itxinfeiFormTables!=null){
                    String sql = String.format("select count(1) from %s where `%s`='%s'",
                            itxinfeiFormTables.getTableName(),
                            itxinfeiFormTableFields.getPhysicalName(),
                            palyload.getArgs()
                    );
                    if(StrUtil.isNotEmpty(palyload.getDataId())){
                        sql+= String.format(" and id='%s'" ,palyload.getArgs().replace("'","\\'") );
                    }
                    int count = databaseDriver.selectCountSql(sql);
                    return count>0;
                }
            }
        }
        return false;
    }

    @Override
    public String getType() {
        return FeedbackType.ONLY_ONE_VALUE.name();
    }
}
