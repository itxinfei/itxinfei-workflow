package com.itxinfei.workflow.api.client.common;

import com.itxinfei.workflow.common.enums.InputType;
import lombok.Data;

/**
 * MethodTypeServer
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 服务端存储的方法类型
 * @date: 2022/12/28 10:10
 */
@Data
public class MethodTypeServer {

    public String type;

    public String name;

    public String description;

    public InputType inputType;
}
