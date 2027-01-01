package com.itxinfei.workflow.client.annocations;

import com.itxinfei.workflow.api.client.common.AssignTypeEnum;
import org.springframework.stereotype.Component;

import java.lang.annotation.*;

/**
 * WorkflowSpelVariables
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 客户端用来处理自定义变量的注解
 * @date: 2022/12/28 10:10
 */
@Documented
@Component
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface WorkflowVariables {

    /**
     * 表达式名称
     *
     * @return
     */
    String key();

    /**
     * 变量表达式
     *
     * @return
     */
    String value();

    /**
     * 描述
     *
     * @return
     */
    String description();


    /**
     * 最大选择数量
     *
     * @return
     */
    int maxSize() default 0;

    /**
     * 候选类型
     *
     * @return
     */
    AssignTypeEnum[] assignType() default {AssignTypeEnum.ASSIGN};


    /**
     * 方法类型
     *
     * @return
     */
    Class methodType();

}
