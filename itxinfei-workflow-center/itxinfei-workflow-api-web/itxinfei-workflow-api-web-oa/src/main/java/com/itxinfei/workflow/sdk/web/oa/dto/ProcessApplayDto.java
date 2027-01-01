package com.itxinfei.workflow.sdk.web.oa.dto;

import lombok.Data;

/*
 * @author itxinfei（心飞为你飞）
 * @description 个人申请流程的搜索项目
 * @date 2023/7/1 11:25
 * @version 1.0
 **/
@Data
public class ProcessApplayDto {
    String name;
    String category;
    String businessKey;

    String status;
    Long pageSize;
    Long pageNum;
}
