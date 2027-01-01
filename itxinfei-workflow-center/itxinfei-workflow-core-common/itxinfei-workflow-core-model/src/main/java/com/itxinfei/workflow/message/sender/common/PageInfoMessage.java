package com.itxinfei.workflow.message.sender.common;

import com.itxinfei.workflow.api.client.common.PageInfo;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageConfig;
import lombok.Data;

/**
 * PageInfoMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 分页消息
 * @date: 2022/12/28 10:10
 */
@Data
public class PageInfoMessage implements Message<PageInfo> {
    private String id;
    private MessageAuth messageAuth;
    private PageInfo palyload;
    private MessageConfig messageConfig;
}
