package com.itxinfei.workflow.process.activiti.handler.form;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.form.validate.FeedbackType;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Form_ValidateTypeHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 获取系统所有校验类型
 * @date: 2022/12/28 10:10
 */
@Component
public class Form_ValidateTypeHandler implements CmdHandler {
    @Override
    public void invoke(Message params, MessageContext messageContext) {
        ArrayList<Map> res = new ArrayList<>();
        FeedbackType[] values = FeedbackType.values();
        for (FeedbackType index: values) {
            HashMap<Object, Object> objectObjectHashMap = new HashMap<>();
            objectObjectHashMap.put("name",index.name());
            objectObjectHashMap.put("type",index.getTypeName());
        }
        messageContext.addResultAndCount("result",res);
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.FORM_TASK_VALIDATE_TYPE.getId();
    }
}
