package com.itxinfei.workflow.cmd.handler;


import com.itxinfei.workflow.api.client.WorkflowProcessConstants;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;

/**
 * FlowHandlerTemplate
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 流程处理器模板
 * @date: 2023/5/13 18:31
 **/
public interface CmdHandler<T> {



    /**
     * 处理方法
     *
     * @param params
     * @param messageContext
     */
    public void invoke(Message<T> params, MessageContext messageContext);

    /**
     * 获取id
     * @return
     */
    public String getId();

    default boolean isAdmin(Message<T> params){
        return  params.getMessageAuth().getCurrentUser().getUserId().equals(WorkflowProcessConstants.ADMIN_ID);
    }
}
