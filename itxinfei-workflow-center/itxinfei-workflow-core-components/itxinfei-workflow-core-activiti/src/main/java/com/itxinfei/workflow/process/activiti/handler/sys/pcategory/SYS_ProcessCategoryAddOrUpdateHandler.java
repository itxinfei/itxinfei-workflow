package com.itxinfei.workflow.process.activiti.handler.sys.pcategory;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.itxinfei.workflow.api.client.WorkflowProcessConstants;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessCategoryMessage;
import com.itxinfei.workflow.message.sys.SystemUserMessage;
import com.itxinfei.workflow.message.sys.pojo.ProcessCategory;
import com.itxinfei.workflow.message.sys.pojo.SystemUser;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowProcessCategoryMapper;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowSystemUserMapper;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowProcessCategory;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowSystemUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 流程分类新增或修改
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_ProcessCategoryAddOrUpdateHandler implements CmdHandler<ProcessCategoryMessage> {

    @Autowired
    private WorkflowProcessCategoryMapper itxinfeiProcessCategoryMapper;
    @Autowired
    private WorkflowUserAppMapper itxinfeiUserAppMapper;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        ProcessCategory processCategory = (ProcessCategory) params.getPalyload();
        WorkflowProcessCategory itxinfeiProcessCategory = new WorkflowProcessCategory();
        BeanUtils.copyProperties(processCategory,itxinfeiProcessCategory);
        if(itxinfeiProcessCategory.getId()!=null){
            WorkflowProcessCategory dbCategory = itxinfeiProcessCategoryMapper.selectById(itxinfeiProcessCategory.getId());
            if(dbCategory!=null){
                // 修改权限判断
                boolean canEdit = isAdmin(params);
                if(!canEdit){
                    List<String> userAppIdsList = itxinfeiUserAppMapper.getUserAppIdsList(params.getMessageAuth().getCurrentUser().getUserId());
                    canEdit = userAppIdsList.contains(dbCategory.getUserAppId());
                }
                if(canEdit){
                    if(StrUtil.isNotEmpty(itxinfeiProcessCategory.getName())){
                        int count = itxinfeiProcessCategoryMapper.checkName(dbCategory.getId(), itxinfeiProcessCategory.getName(),dbCategory.getUserAppId());
                        if(count!=0){
                            messageContext.addError("msg","分类名称重复");
                            return;
                        }
                    }
                    itxinfeiProcessCategory.setCreatedTime(null);
                    itxinfeiProcessCategoryMapper.updateById(itxinfeiProcessCategory);
                    messageContext.addResultAndCount("msg","操作成功");
                }else{
                    messageContext.addError("msg","无权限操作");
                }
            }else{
                messageContext.addError("msg","修改的数据不存在或已经被删除");
            }
        }else{
            // 新增
            if(StrUtil.isNotEmpty(itxinfeiProcessCategory.getName())&&StrUtil.isNotEmpty(itxinfeiProcessCategory.getUserAppId())){
                int count = itxinfeiProcessCategoryMapper.checkName(null, itxinfeiProcessCategory.getName(),itxinfeiProcessCategory.getUserAppId());
                if(count==0){
                    itxinfeiProcessCategory.setCreatedTime(new Date());
                    itxinfeiProcessCategory.setOrd(System.currentTimeMillis());
                    itxinfeiProcessCategoryMapper.insert(itxinfeiProcessCategory);
                    messageContext.addResultAndCount("msg","操作成功");
                }else{
                    messageContext.addError("msg","分类名称重复");
                }
            }else{
                messageContext.addError("msg","缺失名称或AppId参数");
            }
        }
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_PROCESSS_CATEGORY_ADD_OR_UPDATE.getId();
    }
}
