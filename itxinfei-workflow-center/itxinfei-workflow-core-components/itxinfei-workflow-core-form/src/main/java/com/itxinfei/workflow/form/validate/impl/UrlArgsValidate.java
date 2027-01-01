package com.itxinfei.workflow.form.validate.impl;

import com.itxinfei.workflow.api.client.form.ArgsValidated;
import com.itxinfei.workflow.form.validate.ArgValidate;
import com.itxinfei.workflow.form.validate.FeedbackType;
import org.springframework.stereotype.Component;

/**
 * UrlArgsValidate
 *
 * @author itxinfei（心飞为你飞）
 * @describe: URL校验
 * @date: 2022/12/28 10:10
 */
@Component
public class UrlArgsValidate  implements ArgValidate {

    @Override
    public boolean validate(ArgsValidated validated) {
        String args = validated.getArgs();
        return args.contains("www.");
    }

    @Override
    public String getType() {
        return FeedbackType.URL.name();
    }
}
