package com.itxinfei.workflow.form.annocation;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * TableName
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 表名
 * @date: 2022/12/28 10:10
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface TableName {
    String value();
}

