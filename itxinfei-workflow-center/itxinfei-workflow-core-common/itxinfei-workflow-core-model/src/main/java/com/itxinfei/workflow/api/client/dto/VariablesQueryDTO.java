package com.itxinfei.workflow.api.client.dto;

import lombok.Data;

/**
 * VariablesQueryDTO
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 变量查询DTO
 * @date: 2022/12/28 10:10
 */
@Data
public class VariablesQueryDTO extends VariablesBaseDTO {


    /**
     * 查询内容
     */
    private String query;
}
