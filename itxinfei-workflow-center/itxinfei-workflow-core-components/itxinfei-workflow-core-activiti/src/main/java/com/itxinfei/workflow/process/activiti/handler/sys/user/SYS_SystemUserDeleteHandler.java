package com.itxinfei.workflow.process.activiti.handler.sys.user;

import com.itxinfei.workflow.api.client.WorkflowProcessConstants;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.SystemUserMessage;
import com.itxinfei.workflow.message.sys.pojo.SystemUser;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowSystemUserMapper;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowSystemUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 用户删除
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_SystemUserDeleteHandler implements CmdHandler<SystemUserMessage> {

    @Autowired
    private WorkflowUserAppMapper itxinfeiUserAppMapper;
    @Autowired
    private WorkflowSystemUserMapper itxinfeiSystemUserMapper;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        SystemUser systemUser = (SystemUser) params.getPalyload();
        WorkflowSystemUser dbUser = itxinfeiSystemUserMapper.selectById(systemUser.getId());
        if(dbUser!=null){
            if(dbUser.getId().equalsIgnoreCase(WorkflowProcessConstants.ADMIN_ID)){
                messageContext.addError("msg","超管数据不允许操作");
                return;
            }
            if(dbUser.getId().equals(params.getMessageAuth().getCurrentUser().getUserId())||isAdmin(params)){
                int count = itxinfeiUserAppMapper.userAppCount(systemUser.getId());
                if(count==0){
                    itxinfeiSystemUserMapper.deleteById(dbUser.getId());
                    messageContext.addResultAndCount("msg","操作成功");
                }else{
                    messageContext.addError("msg","存在相关应用，不允许删除");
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
        return HandlerIdClientEnum.SYS_SYSTEM_USER_DELETE.getId();
    }
}
