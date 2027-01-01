package com.itxinfei.workflow.client.submit.items;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.itxinfei.workflow.api.client.common.WorkflowVariable;
import com.itxinfei.workflow.api.client.common.MethodType;
import com.itxinfei.workflow.client.annocations.WorkflowVariables;
import com.itxinfei.workflow.client.manager.WorkflowSubmitHandlerManager;
import com.itxinfei.workflow.client.manager.WorkflowVariableHandlerManager;
import com.itxinfei.workflow.client.template.WorkflowClientApperanceTemplate;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.client.perporties.MessageTcpSenderProperties;
import com.itxinfei.workflow.submit.SubmitTemplate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * VaribaleMessage
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 系统表达式变量
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class VaribaleMessage implements SubmitTemplate {

    @Autowired
    private WorkflowClientApperanceTemplate itxinfeiClientApperanceTemplate;
    @Autowired
    private MessageTcpSenderProperties messageTcpSenderProperties;

    @Override
    public boolean submit() {
        try {
            Set<WorkflowVariable> itxinfeiVariableSet = WorkflowVariableHandlerManager.getWorkflowVariableSet();
            List<WorkflowVariables> uelList = WorkflowVariableHandlerManager.getUelList();
            //将所有的Spel表达式发送到服务端
            log.info("将所有的表达式发送到服务端,内容有:{}", uelList.stream().map(WorkflowVariables::description).collect(Collectors.toList()));
            for (WorkflowVariables uel : uelList) {
                WorkflowVariable itxinfeiVariable = new WorkflowVariable(uel.key(), uel.value(), uel.description(), uel.maxSize(), CollectionUtil.newArrayList(uel.assignType()));
                Class aClass = uel.methodType();
                Map<String, Object> beansOfType = SpringUtil.getBeansOfType(aClass);
                if (ObjectUtil.isNotNull(beansOfType) && beansOfType.size() > 0) {
                    Map.Entry firstEntry = beansOfType.entrySet().iterator().next();
                    Object value = firstEntry.getValue();
                    itxinfeiVariable.setMethodType((MethodType) value);
                }
                itxinfeiVariableSet.add(itxinfeiVariable);
            }
            if (itxinfeiVariableSet.size() > 0) {
                List<WorkflowVariable> itxinfeiVariablesList = new ArrayList<>();
                itxinfeiVariablesList.addAll(itxinfeiVariableSet);
                WorkflowVariableHandlerManager.setWorkflowVariableSet(itxinfeiVariableSet);
                for (String tenantId : messageTcpSenderProperties.getSources().keySet()) {
                    itxinfeiClientApperanceTemplate.sendVariable(tenantId, itxinfeiVariablesList);
                }
                return true;
            } else {
                log.info("没有需要同步的表达式，不再同步");
                //移除当前任务
                WorkflowSubmitHandlerManager.removeSubmitTemplate(this);
                return true;
            }
        } catch (Exception e) {
            return false;
        }
    }
}
