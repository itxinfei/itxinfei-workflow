package com.itxinfei.workflow.process.activiti.handler.sys.app;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.UserAppMessage;
import com.itxinfei.workflow.message.sys.pojo.UserApp;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowUserApp;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 用户应用新增
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_UserAppAddOrUpdateHandler implements CmdHandler<UserAppMessage> {

    @Autowired
    private WorkflowUserAppMapper itxinfeiUserAppMapper;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        UserApp userApp = (UserApp) params.getPalyload();
        WorkflowUserApp itxinfeiUserApp = new WorkflowUserApp();
        BeanUtils.copyProperties(userApp,itxinfeiUserApp);
        if(userApp.getId()!=null){
            WorkflowUserApp dbApp = itxinfeiUserAppMapper.selectById(userApp.getId());
            if(dbApp!=null){
                if(dbApp.getUserId().equals(params.getMessageAuth().getCurrentUser().getUserId())||isAdmin(params)){
                    if(StrUtil.isNotEmpty(itxinfeiUserApp.getAppId())){
                        int count = itxinfeiUserAppMapper.checkID(dbApp.getId(), itxinfeiUserApp.getAppId());
                        if(count!=0){
                            messageContext.addError("msg","ID已经被占用");
                            return;
                        }
                    }
                    itxinfeiUserApp.setCreatedTime(null);
                    itxinfeiUserApp.setUpdatedTime(new Date());
                    itxinfeiUserAppMapper.updateById(itxinfeiUserApp);
                    messageContext.addResultAndCount("msg","操作成功");
                }else{
                    messageContext.addError("msg","无权限操作");
                }
            }else{
                messageContext.addError("msg","修改的数据不存在或已经被删除");
            }
        }else{
            // 新增
            if(StrUtil.isNotEmpty(itxinfeiUserApp.getAppId())){
                int count = itxinfeiUserAppMapper.checkID(null, itxinfeiUserApp.getAppId());
                if(count==0){
                    itxinfeiUserApp.setUserId(params.getMessageAuth().getCurrentUser().getUserId());
                    itxinfeiUserApp.setCreatedTime(new Date());
                    itxinfeiUserApp.setStatus(1);
                    itxinfeiUserAppMapper.insert(itxinfeiUserApp);
                    messageContext.addResultAndCount("msg","操作成功");
                }else{
                    messageContext.addError("msg","ID已经被占用");
                }
            }else{
                messageContext.addError("msg","应用ID不能为空");
            }
        }
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_USER_APP_ADD_OR_UPDATE.getId();
    }
}
