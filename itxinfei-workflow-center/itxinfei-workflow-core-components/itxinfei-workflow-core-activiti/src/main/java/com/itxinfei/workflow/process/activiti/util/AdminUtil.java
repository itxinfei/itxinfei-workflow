package com.itxinfei.workflow.process.activiti.util;

import com.itxinfei.workflow.api.client.WorkflowProcessConstants;
import com.itxinfei.workflow.message.Message;

/*
 * @author itxinfei（心飞为你飞）
 * @description //TODO
 * @date 2023/6/28 20:47
 * @version 1.0
 **/
public class AdminUtil {

    public static boolean isAdmin(Message message){
        if(message.getMessageAuth().getCurrentUser()!=null&&message.getMessageAuth().getCurrentUser().getUserId()!=null){
            return message.getMessageAuth().getCurrentUser().getUserId().equals(WorkflowProcessConstants.ADMIN_ID);
        }
        return false;
    }
}
