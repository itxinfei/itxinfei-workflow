package com.itxinfei.workflow.form.sql.manage;

import com.itxinfei.workflow.form.pojo.BasePojo;
import com.itxinfei.workflow.form.sql.enums.FunctionEnum;

/**
 * SqlExchangeHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: Sql转换器统一模板
 * @date: 2022/12/28 10:10
 */
public interface WorkflowSqlExchangeHandler {

    public String exchangeSql(BasePojo... object);

    FunctionEnum getFunctionEnum();


}
