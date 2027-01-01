package com.itxinfei.workflow.process.activiti.handler.sys.user;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.KeyUtil;
import cn.hutool.crypto.digest.BCrypt;
import cn.hutool.crypto.symmetric.SymmetricAlgorithm;
import cn.hutool.jwt.JWT;
import cn.hutool.jwt.JWTUtil;
import cn.hutool.jwt.signers.JWTSigner;
import cn.hutool.jwt.signers.JWTSignerUtil;
import com.itxinfei.workflow.api.client.WorkflowProcessConstants;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.common.dtos.PageResponseResult;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.CurrentUser;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageAuth;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.SystemUserMessage;
import com.itxinfei.workflow.message.sys.pojo.SystemUser;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowSystemUserMapper;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowSystemUser;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 用户列表查询处理器
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_SystemUserLoginHandler implements CmdHandler<SystemUserMessage> {

    @Autowired
    private WorkflowSystemUserMapper itxinfeiSystemUserMapper;

    private String tokenKey = "ITXINFEI_PROCESS_FLOW";

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        SystemUser systemUser = (SystemUser) params.getPalyload();
        if(StrUtil.isNotEmpty(systemUser.getUsername())&&StrUtil.isNotEmpty(systemUser.getPassword())){
            WorkflowSystemUser itxinfeiSystemUser = itxinfeiSystemUserMapper.selectByUsername(systemUser.getUsername());
            if(itxinfeiSystemUser!=null){
                if(BCrypt.checkpw(systemUser.getPassword(),itxinfeiSystemUser.getPassword())){
                    if(itxinfeiSystemUser.getStatus()==1){
                        Map<String,Object> map = new HashMap<>();
                        map.put("id",itxinfeiSystemUser.getId());
                        map.put("name",itxinfeiSystemUser.getName());
                        map.put("admin", WorkflowProcessConstants.ADMIN_ID.equals(itxinfeiSystemUser.getName()));
                        String token = JWTUtil.createToken(map, tokenKey.getBytes());
                        map.put("token",token);
                        messageContext.addResultAndCount("result",map);
                    }else{
                        messageContext.addError("msg","该账户被限制使用");
                    }
                }else{
                    messageContext.addError("msg","用户名或密码不正确");
                }
            }else{
                messageContext.addError("msg","用户名或密码不正确");
            }
        }else{
            messageContext.addError("msg","用户名和密码是必传参数");
        }
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_SYSTEM_USER_LOGIN.getId();
    }
}
