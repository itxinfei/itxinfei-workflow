package com.itxinfei.workflow.api.client.form;

import lombok.Data;

/**
 * FormPublisk
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 表单发布
 * @date: 2022/12/28 10:10
 */
@Data
public class FormPublish {

    /**
     * 表单id
     */
    private String modelId;

    /**
     * 版本号
      */
    private String version;


    /**
     * 表单详情
     */
    private String formDetail;

    /**
     * 物理表名
     */
    private String tableName;

}
