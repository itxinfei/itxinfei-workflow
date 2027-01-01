package com.itxinfei.workflow.form.validate.impl;

import com.itxinfei.workflow.api.client.form.ArgsValidated;
import com.itxinfei.workflow.form.validate.ArgValidate;
import com.itxinfei.workflow.form.validate.FeedbackType;
import org.springframework.stereotype.Component;

/**
 * StringArgsValidate
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 字符串校验组件
 * @date: 2022/12/28 10:10
 */
@Component
public class StringArgsValidate implements ArgValidate {

    private static final String INPUT_REGEX = "^[\\p{L}\\p{N}\\p{P}\\p{Z}]+$";

    @Override
    public boolean validate(ArgsValidated validated) {
        String args = validated.getArgs();
        return args.matches(INPUT_REGEX);
    }

    @Override
    public String getType() {
        return FeedbackType.STRING.name();
    }
}
