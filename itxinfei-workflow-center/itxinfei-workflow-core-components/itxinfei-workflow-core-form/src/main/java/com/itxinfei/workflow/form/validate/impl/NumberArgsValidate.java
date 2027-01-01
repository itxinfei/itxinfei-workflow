package com.itxinfei.workflow.form.validate.impl;

import com.itxinfei.workflow.api.client.form.ArgsValidated;
import com.itxinfei.workflow.form.validate.ArgValidate;
import com.itxinfei.workflow.form.validate.FeedbackType;
import org.springframework.stereotype.Component;

/**
 * NumberArgsValidate
 *
 * @author itxinfei（心飞为你飞）
 * @describe: TODO
 * @date: 2022/12/28 10:10
 */
@Component
public class NumberArgsValidate implements ArgValidate {
    private static final String NUMBER_REGEX = "^[-+]?\\d+(\\.\\d+)?$";

    @Override
    public boolean validate(ArgsValidated validated) {
        String args = validated.getArgs();
        return args.matches(NUMBER_REGEX);
    }

    @Override
    public String getType() {
        return FeedbackType.NUMBER.name();
    }
}
