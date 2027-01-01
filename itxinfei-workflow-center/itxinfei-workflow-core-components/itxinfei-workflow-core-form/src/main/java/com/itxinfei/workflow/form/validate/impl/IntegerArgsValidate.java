package com.itxinfei.workflow.form.validate.impl;

import com.itxinfei.workflow.api.client.form.ArgsValidated;
import com.itxinfei.workflow.form.validate.ArgValidate;
import com.itxinfei.workflow.form.validate.FeedbackType;
import org.springframework.stereotype.Component;

/**
 * IntegerArgsValidate
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 整数校验
 * @date: 2022/12/28 10:10
 */
@Component
public class IntegerArgsValidate implements ArgValidate {
    private static final String INTEGER_REGEX = "^[-+]?\\d+$";

    @Override
    public boolean validate(ArgsValidated validated) {
        String args = validated.getArgs();
        return args.matches(INTEGER_REGEX);
    }

    @Override
    public String getType() {
        return FeedbackType.INTEGER.name();
    }
}

