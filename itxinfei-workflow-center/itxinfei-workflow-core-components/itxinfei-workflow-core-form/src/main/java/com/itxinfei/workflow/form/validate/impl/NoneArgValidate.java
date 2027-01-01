package com.itxinfei.workflow.form.validate.impl;

import com.itxinfei.workflow.api.client.form.ArgsValidated;
import com.itxinfei.workflow.form.validate.ArgValidate;
import com.itxinfei.workflow.form.validate.FeedbackType;
import com.itxinfei.workflow.form.validate.ValidateManager;
import org.springframework.stereotype.Component;

/**
 * NoneArgValidate
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 不校验
 * @date: 2022/12/28 10:10
 */
@Component
public class NoneArgValidate implements ArgValidate{

    @Override
    public boolean validate(ArgsValidated validated) {
        String args = validated.getArgs();
        return true;
    }

    @Override
    public String getType() {
        return FeedbackType.NONE.name();
    }
}
