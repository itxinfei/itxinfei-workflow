package com.itxinfei.workflow.process.activiti.handler.sys.user;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.SystemUserMessage;
import com.itxinfei.workflow.message.sys.pojo.SystemUser;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowSystemUserMapper;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowSystemUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 重置用户密码
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_SystemUserResetPasswordHandler implements CmdHandler<SystemUserMessage> {

    @Autowired
    private WorkflowSystemUserMapper itxinfeiSystemUserMapper;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        SystemUser systemUser = (SystemUser) params.getPalyload();
        WorkflowSystemUser itxinfeiSystemUser = new WorkflowSystemUser();
        if(systemUser.getId()!=null){
            WorkflowSystemUser dbUser = itxinfeiSystemUserMapper.selectById(systemUser.getId());
            if(dbUser!=null){
                if(dbUser.getId().equals(params.getMessageAuth().getCurrentUser().getUserId())||isAdmin(params)){
                    itxinfeiSystemUser.setPassword(BCrypt.hashpw(SYS_SystemUserAddOrUpdateHandler.DEFAULT_PASSWORD,dbUser.getSalt()));
                    itxinfeiSystemUser.setId(dbUser.getId());
                    itxinfeiSystemUserMapper.updateById(itxinfeiSystemUser);
                    messageContext.addResultAndCount("msg","操作成功");
                }
            }else{
                messageContext.addError("msg","无权限操作");
            }
        }else{
            messageContext.addError("msg","修改的数据不存在或已经被删除");
        }
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_SYSTEM_USER_RESET_PASSWORD.getId();
    }
}
