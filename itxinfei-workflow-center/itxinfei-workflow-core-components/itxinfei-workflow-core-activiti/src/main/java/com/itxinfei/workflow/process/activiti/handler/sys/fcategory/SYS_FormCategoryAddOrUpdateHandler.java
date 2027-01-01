package com.itxinfei.workflow.process.activiti.handler.sys.fcategory;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.form.mapper.WorkflowFormCategoryMapper;
import com.itxinfei.workflow.form.pojo.WorkflowFormCategory;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.ProcessCategoryMessage;
import com.itxinfei.workflow.message.sys.pojo.ProcessCategory;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 表单分类新增或修改
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_FormCategoryAddOrUpdateHandler implements CmdHandler<ProcessCategoryMessage> {

    @Autowired
    private WorkflowFormCategoryMapper itxinfeiFormCategoryMapper;
    @Autowired
    private WorkflowUserAppMapper itxinfeiUserAppMapper;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        ProcessCategory processCategory = (ProcessCategory) params.getPalyload();
        WorkflowFormCategory itxinfeiFormCategory = new WorkflowFormCategory();
        BeanUtils.copyProperties(processCategory,itxinfeiFormCategory);
        if(itxinfeiFormCategory.getId()!=null){
            WorkflowFormCategory dbCategory = itxinfeiFormCategoryMapper.selectById(itxinfeiFormCategory.getId());
            if(dbCategory!=null){
                // 修改权限判断
                boolean canEdit = isAdmin(params);
                if(!canEdit){
                    List<String> userAppIdsList = itxinfeiUserAppMapper.getUserAppIdsList(params.getMessageAuth().getCurrentUser().getUserId());
                    canEdit = userAppIdsList.contains(dbCategory.getUserAppId());
                }
                if(canEdit){
                    if(StrUtil.isNotEmpty(itxinfeiFormCategory.getName())){
                        int count = itxinfeiFormCategoryMapper.checkName(dbCategory.getId(), itxinfeiFormCategory.getName(),dbCategory.getUserAppId());
                        if(count!=0){
                            messageContext.addError("msg","分类名称重复");
                            return;
                        }
                    }
                    itxinfeiFormCategory.setCreatedTime(null);
                    itxinfeiFormCategoryMapper.updateById(itxinfeiFormCategory);
                    messageContext.addResultAndCount("msg","操作成功");
                }else{
                    messageContext.addError("msg","无权限操作");
                }
            }else{
                messageContext.addError("msg","修改的数据不存在或已经被删除");
            }
        }else{
            // 新增
            if(StrUtil.isNotEmpty(itxinfeiFormCategory.getName())&&StrUtil.isNotEmpty(itxinfeiFormCategory.getUserAppId())){
                int count = itxinfeiFormCategoryMapper.checkName(null, itxinfeiFormCategory.getName(),itxinfeiFormCategory.getUserAppId());
                if(count==0){
                    itxinfeiFormCategory.setCreatedTime(new Date());
                    itxinfeiFormCategory.setOrd(System.currentTimeMillis());
                    itxinfeiFormCategoryMapper.insert(itxinfeiFormCategory);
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
        return HandlerIdClientEnum.SYS_FORM_CATEGORY_ADD_OR_UPDATE.getId();
    }
}
