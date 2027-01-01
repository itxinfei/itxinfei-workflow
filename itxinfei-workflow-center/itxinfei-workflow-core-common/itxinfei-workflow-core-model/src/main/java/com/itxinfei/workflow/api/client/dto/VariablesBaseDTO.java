package com.itxinfei.workflow.api.client.dto;

import lombok.Data;

/**
 * BaseDTO
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 变量基础DTO
 * @date: 2022/12/28 10:10
 */
@Data
public class VariablesBaseDTO {

    /**
     * 变量类型
     */
    private String variableType;

    /**
     * 方法坐标
     */
    private String type;
}
