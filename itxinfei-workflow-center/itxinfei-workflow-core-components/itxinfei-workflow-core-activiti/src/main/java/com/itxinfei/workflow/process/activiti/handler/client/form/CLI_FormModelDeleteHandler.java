package com.itxinfei.workflow.process.activiti.handler.client.form;

import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.form.mapper.WorkflowFormModelMapper;
import com.itxinfei.workflow.form.pojo.WorkflowFormModel;
import com.itxinfei.workflow.form.service.WorkflowFormModelService;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessModelMessage;
import com.itxinfei.workflow.message.sys.pojo.ProcessModel;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowProcessFormMapper;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 用户表单删除
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class CLI_FormModelDeleteHandler implements CmdHandler<ProcessModelMessage> {

    @Autowired
    private WorkflowUserAppMapper itxinfeiUserAppMapper;
    @Autowired
    private WorkflowFormModelMapper itxinfeiFormModelMapper;
    @Autowired
    private WorkflowProcessFormMapper itxinfeiProcessFormMapper;
    @Autowired
    private WorkflowFormModelService itxinfeiFormModelService;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        ProcessModel processModel = (ProcessModel) params.getPalyload();
        WorkflowFormModel itxinfeiFormModel = itxinfeiFormModelMapper.selectById(processModel.getId());
        if(itxinfeiFormModel!=null){
            boolean canEdit = isAdmin(params);
            if(!canEdit){
                List<String> userAppIdsList = itxinfeiUserAppMapper.getUserAppIdsList(processModel.getAdminId());
                canEdit = userAppIdsList.contains(itxinfeiFormModel.getTenantId());
            }
            if(canEdit){
                long count = itxinfeiProcessFormMapper.countFormId(itxinfeiFormModel.getId(),itxinfeiFormModel.getTenantId());
                if(count==0){
                    itxinfeiFormModelService.deleteByModelId(itxinfeiFormModel.getId());
                    messageContext.addResultAndCount("msg","操作成功");
                }else{
                    messageContext.addError("msg","存在相关流程实例，不允许删除");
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
        return HandlerIdClientEnum.CLI_FORM_MODEL_DELETE.getId();
    }
}
