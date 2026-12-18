package com.itxinfei.workflow.process.activiti.service.impl;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.form.FormDataList;
import com.itxinfei.workflow.common.dtos.PageResponseResult;
import com.itxinfei.workflow.form.mapper.DynamicTableMapper;
import com.itxinfei.workflow.form.mapper.WorkflowFormTablesMapper;
import com.itxinfei.workflow.form.pojo.WorkflowFormTables;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.form.FormDataListMessage;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowProcessFormMapper;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowSystemUserMapper;
import com.itxinfei.workflow.process.activiti.service.FormManagerService;
import com.itxinfei.workflow.process.activiti.util.AdminUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/*
 * @author itxinfei
 * @description 表单的CRUD
 * @date 2023/7/10 20:27
 * @version 1.0
 **/
@Transactional
@Service
public class FormManagerServiceImpl implements FormManagerService {

    @Autowired
    private WorkflowFormTablesMapper itxinfeiFormTablesMapper;

    @Autowired
    private DynamicTableMapper dynamicTableMapper;

    @Autowired
    private WorkflowSystemUserMapper itxinfeiSystemUserMapper;

    @Autowired
    private WorkflowProcessFormMapper itxinfeiProcessFormMapper;

    /**
     * 查询一张表的列表数据
     * @param params
     * @param messageContext
     */
    @Override
    public void queryFormDataList(FormDataListMessage params, MessageContext messageContext) {
        FormDataList palyload = params.getPalyload();
        WorkflowFormTables itxinfeiFormTables = itxinfeiFormTablesMapper.selectById(palyload.getTableId());
        if(itxinfeiFormTables!=null){
            if(itxinfeiFormTables.getModelId().equals(palyload.getFormId())){
                palyload.checkParam();
                Long current = palyload.getCurrent();
                palyload.setCurrent((palyload.getCurrent()-1)*palyload.getPageSize());
                List<Map> data = dynamicTableMapper.listTableDataForPage(itxinfeiFormTables, palyload);
                long total = dynamicTableMapper.countTableDataForPage(itxinfeiFormTables, palyload);
                PageResponseResult responseResult = new PageResponseResult(current,palyload.getPageSize(),total);
                responseResult.setData(data);
                messageContext.addResultAndCount("result",responseResult);
            }else{
                messageContext.addError("msg","无权限读取该表数据");
            }
        }else{
            messageContext.addError("msg","未找到对应单");
        }
    }

    /**
     * 删除一条数据
     * @param params
     * @param messageContext
     */
    @Override
    public void deleteFormData(FormDataListMessage params, MessageContext messageContext) {
        FormDataList palyload = params.getPalyload();
        WorkflowFormTables itxinfeiFormTables = itxinfeiFormTablesMapper.selectById(palyload.getTableId());
        if(itxinfeiFormTables!=null){
            if(StrUtil.isNotEmpty(palyload.getDataId())) {
                boolean canDelete = AdminUtil.isAdmin(params);// 超级管理员可删除
                if(!canDelete){ // 应用管理员可删除
                    canDelete = itxinfeiSystemUserMapper.selectById(params.getMessageAuth().getCurrentUser().getUserId())==null;
                }
                if(!canDelete) {// 自己是否可删除
                    Map map = dynamicTableMapper.listTableDataById(itxinfeiFormTables, palyload.getDataId());
                    if (map != null) {
                        String userId = (String) map.get("user_id");
                        canDelete = params.getMessageAuth().getCurrentUser().getUserId().equals(userId);
                    }
                }
                if (canDelete) {
                    // 判断数据是否被流程使用了
                    int count = itxinfeiProcessFormMapper.countByDataId(palyload.getDataId());
                    if(count==0){
                        dynamicTableMapper.deleteById(itxinfeiFormTables,palyload.getDataId());
                        messageContext.addResultAndCount("msg", "删除成功");
                    }else {
                        messageContext.addError("msg", "数据已经被流程使用，不允许删除");
                    }
                } else {
                    messageContext.addError("msg", "无权限删除表数据");
                }
            }else {
                messageContext.addError("msg","未找到对应数据");
            }
        }else{
            messageContext.addError("msg","未找到对应表单");
        }
    }
}
