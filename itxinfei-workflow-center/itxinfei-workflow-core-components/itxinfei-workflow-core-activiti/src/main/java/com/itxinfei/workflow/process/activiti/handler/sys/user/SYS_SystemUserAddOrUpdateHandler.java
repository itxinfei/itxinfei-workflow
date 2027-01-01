package com.itxinfei.workflow.process.activiti.handler.sys.user;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.itxinfei.workflow.api.client.WorkflowProcessConstants;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.SystemUserMessage;
import com.itxinfei.workflow.message.sys.UserAppMessage;
import com.itxinfei.workflow.message.sys.pojo.SystemUser;
import com.itxinfei.workflow.message.sys.pojo.UserApp;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowSystemUserMapper;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowSystemUser;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowUserApp;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 用户新增
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_SystemUserAddOrUpdateHandler implements CmdHandler<SystemUserMessage> {

    @Autowired
    private WorkflowSystemUserMapper itxinfeiSystemUserMapper;

    public final static String DEFAULT_PASSWORD = "888itxinfei.CN764%...";

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        SystemUser systemUser = (SystemUser) params.getPalyload();
        WorkflowSystemUser itxinfeiSystemUser = new WorkflowSystemUser();
        BeanUtils.copyProperties(systemUser,itxinfeiSystemUser);
        if(systemUser.getId()!=null){
            WorkflowSystemUser dbUser = itxinfeiSystemUserMapper.selectById(systemUser.getId());
            if(dbUser!=null){
                if(dbUser.getId().equalsIgnoreCase(WorkflowProcessConstants.ADMIN_ID)){
                    messageContext.addError("msg","超管数据不允许操作");
                    return;
                }
                if(dbUser.getId().equals(params.getMessageAuth().getCurrentUser().getUserId())||isAdmin(params)){
                    if(StrUtil.isNotEmpty(itxinfeiSystemUser.getUsername())){
                        int count = itxinfeiSystemUserMapper.checkUsername(dbUser.getId(), itxinfeiSystemUser.getUsername());
                        if(count!=0){
                            messageContext.addError("msg","账户名已经被占用");
                            return;
                        }
                    }
                    if(StrUtil.isNotEmpty(itxinfeiSystemUser.getPassword())){//修改密码
                        itxinfeiSystemUser.setPassword(BCrypt.hashpw(itxinfeiSystemUser.getPassword(),dbUser.getSalt()));
                    }
                    itxinfeiSystemUser.setCreatedTime(null);
                    itxinfeiSystemUserMapper.updateById(itxinfeiSystemUser);
                    messageContext.addResultAndCount("msg","操作成功");
                }else{
                    messageContext.addError("msg","无权限操作");
                }
            }else{
                messageContext.addError("msg","修改的数据不存在或已经被删除");
            }
        }else{
            // 新增
            if(StrUtil.isNotEmpty(itxinfeiSystemUser.getUsername())){
                int count = itxinfeiSystemUserMapper.checkUsername(null, itxinfeiSystemUser.getUsername());
                if(count==0){
                    itxinfeiSystemUser.setCreatedTime(new Date());
                    itxinfeiSystemUser.setStatus(1);
                    itxinfeiSystemUser.setSalt(BCrypt.gensalt());
                    if(StrUtil.isEmpty(itxinfeiSystemUser.getPassword())){
                        itxinfeiSystemUser.setPassword(SYS_SystemUserAddOrUpdateHandler.DEFAULT_PASSWORD);
                    }
                    itxinfeiSystemUser.setPassword(BCrypt.hashpw(itxinfeiSystemUser.getPassword(),itxinfeiSystemUser.getSalt()));
                    itxinfeiSystemUserMapper.insert(itxinfeiSystemUser);
                    messageContext.addResultAndCount("msg","操作成功");
                }else{
                    messageContext.addError("msg","账户名已经被占用");
                }
            }else{
                messageContext.addError("msg","用户和密码不能为空");
            }
        }
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_SYSTEM_USER_ADD_OR_UPDATE.getId();
    }
}
