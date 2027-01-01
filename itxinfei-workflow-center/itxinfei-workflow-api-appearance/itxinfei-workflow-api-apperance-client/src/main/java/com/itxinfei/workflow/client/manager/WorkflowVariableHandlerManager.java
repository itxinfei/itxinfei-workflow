package com.itxinfei.workflow.client.manager;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.itxinfei.workflow.api.client.common.WorkflowVariable;
import com.itxinfei.workflow.api.client.common.MethodType;
import com.itxinfei.workflow.client.annocations.WorkflowVariables;
import com.itxinfei.workflow.client.template.WorkflowClientApperanceTemplate;
import com.itxinfei.workflow.client.variables.VariablesHandler;
import com.itxinfei.workflow.message.MessageContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

import java.util.*;
import java.util.stream.Collectors;

/**
 * WorkflowSpelHandlerManager
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 用戶编写的所有的Spel处理类管理器
 * @date: 2022/12/28 10:10
 */
@Slf4j
public class WorkflowVariableHandlerManager{

    private static Map<String, VariablesHandler> variablesHandlerMap = new HashMap<>();

    private static Set<WorkflowVariable> itxinfeiVariableSet = new HashSet<>();
    private static List<WorkflowVariables> UEL_LIST = new ArrayList<>();

    @Autowired
    private WorkflowClientApperanceTemplate itxinfeiClientApperanceTemplate;


    private static boolean sendFlag = false;


    /**
     * 获取对应的实现类
     *
     * @param type
     * @return
     */
    public static MethodType getMethodTypeByType(String type) {
        for (WorkflowVariable index : itxinfeiVariableSet) {
            if (index.getMethodType().getType().equals(type)) {
                return index.getMethodType();
            }
        }
        return null;
    }

    /**
     * 根据spel表达式获取对应的处理类
     *
     * @param key
     * @return
     */
    public static VariablesHandler getVariableHandler(String key) {
        Set<String> strings = variablesHandlerMap.keySet();
        for (String indexSpel : strings) {
            if (key.contains(indexSpel)) {
                return variablesHandlerMap.get(indexSpel);
            }
        }
        return null;
    }

    /**
     * 设置spel表达式和对应的处理类
     *
     * @param spelValue
     * @param spelHandler
     */
    public static void setVariableHandlerMap(String spelValue, VariablesHandler spelHandler) {
        variablesHandlerMap.put(spelValue, spelHandler);
    }

    /**
     * @param annotation
     */
    public static void addVariables(WorkflowVariables annotation) {
        UEL_LIST.add(annotation);
    }

    /**
     * 获取所有的流程变量列表
     * @param
     */
    public static List<WorkflowVariables> getUelList() {
        return UEL_LIST;
    }

    public static Set<WorkflowVariable> getWorkflowVariableSet(){
        return itxinfeiVariableSet;
    }

    /**
     * 设置变量
     * @param itxinfeiVariables
     */
    public static void setWorkflowVariableSet(Set<WorkflowVariable> itxinfeiVariables){
        itxinfeiVariableSet = itxinfeiVariables;
    }

}
