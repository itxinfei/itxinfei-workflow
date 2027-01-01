package com.itxinfei.workflow.form.autofill.impl;

import com.itxinfei.workflow.form.autofill.AutoFill;
import com.itxinfei.workflow.form.autofill.AutoFillTypeEnum;
import com.itxinfei.workflow.message.CurrentUser;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/*
 * @author itxinfei（心飞为你飞）
 * @description 填充当前时间
 * @date 2023/6/27 9:10
 * @version 1.0
 **/
public class CurrentTimeAutoFill implements AutoFill {

    @Override
    public String fill(CurrentUser currentUser) {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    @Override
    public AutoFillTypeEnum getType() {
        return AutoFillTypeEnum.CURRENT_TIME;
    }

}
