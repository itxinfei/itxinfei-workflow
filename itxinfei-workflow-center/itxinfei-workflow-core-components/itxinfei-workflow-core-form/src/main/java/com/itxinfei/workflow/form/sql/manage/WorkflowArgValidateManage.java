package com.itxinfei.workflow.form.sql.manage;

import com.itxinfei.workflow.form.validate.ArgValidate;
import com.itxinfei.workflow.form.validate.ValidateManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;

import java.util.Map;

/**
 * WorkflowArgValidateManage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 参数校验器管理器
 * @date: 2022/12/28 10:10
 */
@Slf4j
public class WorkflowArgValidateManage implements ApplicationListener<ContextRefreshedEvent> {

    @Autowired
    ApplicationContext applicationContext;

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        log.info("系统参数校验器初始化开始！！！");
        scanValidate();
        log.info("系统参数校验器初始化完成！！！");
    }


    /**
     * 扫描所有的过滤器
     */
    private void scanValidate() {
        Map<String, ArgValidate> beans = applicationContext.getBeansOfType(ArgValidate.class);
        beans.values().stream().forEach(v -> {
            ValidateManager.addValidate(v);
        });
    }
}