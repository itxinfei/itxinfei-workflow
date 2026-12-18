package com.itxinfei.workflow.common.dtos;

import com.itxinfei.workflow.common.enums.AppHttpCodeEnum;
import com.itxinfei.workflow.handler.HandlerIdServerEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import com.alibaba.fastjson.JSON;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 通用的结果返回类
 *
 */
@Data
public class ResponseResultMessage implements Message<ResponseResult> {
    public final static String ID = "RRM";
    private String id = ID;
    MessageAuth messageAuth;
    ResponseResult palyload;
    MessageConfig messageConfig;
}
