package com.itxinfei.workflow.sdk.web.oa.exception;

/*
 * @author itxinfei（心飞为你飞）
 * @description 抛出请求出错
 * @date 2023/6/30 15:49
 * @version 1.0
 **/
public class WorkflowException extends RuntimeException{

    public WorkflowException(String message){
        super(message);
    }

}
