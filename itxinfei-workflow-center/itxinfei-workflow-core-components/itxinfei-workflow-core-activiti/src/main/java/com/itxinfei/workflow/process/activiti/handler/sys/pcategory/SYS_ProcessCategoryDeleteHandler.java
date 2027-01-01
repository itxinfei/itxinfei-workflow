package com.itxinfei.workflow.process.activiti.handler.sys.pcategory;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessCategoryMessage;
import com.itxinfei.workflow.message.sys.pojo.ProcessCategory;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowProcessCategoryMapper;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowProcessCategory;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.RepositoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 流程分类删除
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_ProcessCategoryDeleteHandler implements CmdHandler<ProcessCategoryMessage> {

    @Autowired
    private WorkflowProcessCategoryMapper itxinfeiProcessCategoryMapper;
    @Autowired
    private WorkflowUserAppMapper itxinfeiUserAppMapper;
    @Autowired
    private RepositoryService repositoryService;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        ProcessCategory processCategory = (ProcessCategory) params.getPalyload();
        WorkflowProcessCategory dbCategory = itxinfeiProcessCategoryMapper.selectById(processCategory.getId());
        if(dbCategory!=null){
            // 修改权限判断
            boolean canEdit = isAdmin(params);
            if(!canEdit){
                List<String> userAppIdsList = itxinfeiUserAppMapper.getUserAppIdsList(params.getMessageAuth().getCurrentUser().getUserId());
                canEdit = userAppIdsList.contains(dbCategory.getUserAppId());
            }
            if(canEdit){
                long count = repositoryService.createModelQuery().modelCategory("" + dbCategory.getId()).modelTenantId(processCategory.getUserAppId()).count();
                if(count==0){
                    itxinfeiProcessCategoryMapper.deleteById(processCategory.getId());
                    messageContext.addResultAndCount("msg","操作成功");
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
        return HandlerIdClientEnum.SYS_PROCESSS_CATEGORY_DELETE.getId();
    }
}
