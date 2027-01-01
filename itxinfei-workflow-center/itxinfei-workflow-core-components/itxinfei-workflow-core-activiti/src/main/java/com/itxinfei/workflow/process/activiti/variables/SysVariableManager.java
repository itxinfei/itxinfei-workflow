package com.itxinfei.workflow.process.activiti.variables;

import cn.hutool.core.util.ObjectUtil;
import com.itxinfei.workflow.api.client.common.WorkflowVariable;
import com.itxinfei.workflow.api.client.common.WorkflowVariableServer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * SysVariableManager
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 系统变量管理类
 * @date: 2022/12/28 10:10
 */
public class SysVariableManager {

    //租户id  变量key  变量对象
    private static Map<String,Map<String, WorkflowVariableServer>> SYS_VARIABLE = new ConcurrentHashMap<>();

    public static List<WorkflowVariableServer> getTenantVariable(String tenantId){
        if(SYS_VARIABLE.get(tenantId) == null){
            return new ArrayList<>();
        }
        return SYS_VARIABLE.get(tenantId).values().stream().collect(Collectors.toList());
    }

    public static WorkflowVariableServer getVariable(String tenantId,String key){
        return SYS_VARIABLE.get(tenantId).get(key);
    }

    /**
     * 新增变量
     * @param itxinfeiVariable
     */
    public static void addVariable(String tenantId,WorkflowVariableServer itxinfeiVariable){
        Map<String, WorkflowVariableServer> stringWorkflowVariableMap = SYS_VARIABLE.get(tenantId);
        if(stringWorkflowVariableMap == null){
            stringWorkflowVariableMap = new HashMap<>();
        }
        stringWorkflowVariableMap.put(itxinfeiVariable.getKey(),itxinfeiVariable);
        SYS_VARIABLE.put(tenantId,stringWorkflowVariableMap);
    }

    /**
     * 初始化和更新变量
     * @param tenantId
     * @param itxinfeiVariables
     */
    public static synchronized void cleanAndSetVariable(String tenantId,List<WorkflowVariableServer> itxinfeiVariables){
        //清空原有列表
        Map<String, WorkflowVariableServer> stringWorkflowVariableMap = new HashMap<>();
        for (WorkflowVariableServer itxinfeiVariable : itxinfeiVariables) {
            stringWorkflowVariableMap.put(itxinfeiVariable.getKey(),itxinfeiVariable);
        }
        SYS_VARIABLE.remove(tenantId);
        SYS_VARIABLE.put(tenantId,stringWorkflowVariableMap);
    }
}