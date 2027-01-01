package com.itxinfei.workflow.client.handler.event.annotation;

import org.springframework.stereotype.Component;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/*
 * @author itxinfei（心飞为你飞）
 * @description 监听一个流程开始事件
 * @date 2023/5/28 15:32
 * @version 1.0
 **/
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
public @interface ActivitiProcessStart {

}
