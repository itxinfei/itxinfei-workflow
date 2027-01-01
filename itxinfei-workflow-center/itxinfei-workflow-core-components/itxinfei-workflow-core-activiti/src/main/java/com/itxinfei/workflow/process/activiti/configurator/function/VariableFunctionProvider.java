package com.itxinfei.workflow.process.activiti.configurator.function;

import com.itxinfei.workflow.process.activiti.util.VariableUtil;
import org.activiti.core.el.ActivitiElContext;
import org.activiti.core.el.CustomFunctionProvider;

import java.lang.reflect.Method;

/**
 * VariableFunctionProvider
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 系统内置变量函数
 * @date: 2022/12/28 10:10
 */
public class VariableFunctionProvider implements CustomFunctionProvider {

    //提供内置表达式
    @Override
    public void addCustomFunctions(ActivitiElContext activitiElContext) {
        Class<VariableUtil> variableUtilClass = VariableUtil.class;
        Method[] methods = variableUtilClass.getMethods();
        for (Method method : methods) {
            if(method.getName().equals("itxinfeiVarLocal")){
                activitiElContext.setFunction("","itxinfeiVarLocal", method);
            }
            if(method.getName().equals("exchange")){
                activitiElContext.setFunction("", method.getName(), method);
            }
        }
    }
}
