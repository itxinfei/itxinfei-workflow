package com.itxinfei.workflow.form.autofill.impl;

import com.itxinfei.workflow.form.autofill.AutoFill;
import com.itxinfei.workflow.form.autofill.AutoFillTypeEnum;
import com.itxinfei.workflow.message.CurrentUser;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/*
 * @author itxinfei（心飞为你飞）
 * @description 填充UUID
 * @date 2023/6/27 9:10
 * @version 1.0
 **/
public class CurrentUuidAutoFill implements AutoFill {

    @Override
    public String fill(CurrentUser currentUser) {
        return UUID.randomUUID().toString().replace("-","");
    }

    @Override
    public AutoFillTypeEnum getType() {
        return AutoFillTypeEnum.CURRENT_UUID;
    }

}
