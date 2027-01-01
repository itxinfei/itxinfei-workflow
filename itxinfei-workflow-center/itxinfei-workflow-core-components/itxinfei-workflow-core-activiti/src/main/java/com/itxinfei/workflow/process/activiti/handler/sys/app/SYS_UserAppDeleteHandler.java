package com.itxinfei.workflow.process.activiti.handler.sys.app;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.form.mapper.WorkflowFormModelMapper;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.UserAppMessage;
import com.itxinfei.workflow.message.sys.pojo.UserApp;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowUserApp;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.repository.Model;
import org.activiti.engine.repository.ProcessDefinition;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 用户应用删除
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_UserAppDeleteHandler implements CmdHandler<UserAppMessage> {

    @Autowired
    private WorkflowUserAppMapper itxinfeiUserAppMapper;
    @Autowired
    private RepositoryService repositoryService;
    @Autowired
    private WorkflowFormModelMapper itxinfeiFormModelMapper;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        UserApp userApp = (UserApp) params.getPalyload();
        WorkflowUserApp dbApp = itxinfeiUserAppMapper.selectById(userApp.getId());
        if(dbApp!=null){
            if(dbApp.getUserId().equals(params.getMessageAuth().getCurrentUser().getUserId())||isAdmin(params)){
                String appId = dbApp.getAppId();
                Model model = repositoryService.createModelQuery().modelTenantId(appId).singleResult();
                if(model==null){
                    int count = itxinfeiFormModelMapper.selectAllByTenantIdInt(appId);
                    if(count==0){
                        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery().processDefinitionTenantId(appId).singleResult();
                        if(processDefinition==null){
                            itxinfeiUserAppMapper.deleteById(dbApp.getId());
                            messageContext.addResultAndCount("msg","操作成功");
                        }else{
                            messageContext.addError("msg","存在相关流程定义，不允许删除");
                        }
                    }else{
                        messageContext.addError("msg","存在相关表单设计，不允许删除");
                    }
                }else{
                    messageContext.addError("msg","存在相关流程设计，不允许删除");
                }
            }else{
                messageContext.addError("msg","无权限操作");
            }
        }else{
            messageContext.addError("msg","删除的数据不存在或已经被删除");
        }
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_USER_APP_DELETE.getId();
    }
}
