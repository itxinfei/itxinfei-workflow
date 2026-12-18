package com.itxinfei.workflow.form.validate;

import com.itxinfei.workflow.api.client.form.ArgsValidated;

/**
 * 参数校验模板类
 */
public interface ArgValidate {

    public boolean validate(ArgsValidated args);


    public String getType();

}
