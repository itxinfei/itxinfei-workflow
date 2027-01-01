package com.itxinfei.workflow.sdk.web.oa.service.impl;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.processdefinition.ProcessDesignModel;
import com.itxinfei.workflow.client.template.WorkflowClientApperanceTemplate;
import com.itxinfei.workflow.common.enums.ModelTypeEnum;
import com.itxinfei.workflow.common.enums.ProcessStatusEnum;
import com.itxinfei.workflow.message.CurrentUser;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.pojo.ProcessCategory;
import com.itxinfei.workflow.message.sys.pojo.ProcessInstance;
import com.itxinfei.workflow.message.sys.pojo.ProcessModel;
import com.itxinfei.workflow.sdk.web.oa.dto.ProcessApplayDto;
import com.itxinfei.workflow.sdk.web.oa.exception.WorkflowException;
import com.itxinfei.workflow.sdk.web.oa.service.CurrentUserService;
import com.itxinfei.workflow.sdk.web.oa.service.ProcessService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/*
 * @author itxinfei（心飞为你飞）
 * @description 对接流程中心
 * @date 2023/6/30 14:51
 * @version 1.0
 **/
@Service
public class ProcessServiceImpl implements ProcessService {

    @Autowired
    WorkflowClientApperanceTemplate itxinfeiClientApperanceTemplate;

    @Autowired
    CurrentUserService currentUserService;

    @Override
    public List<ProcessCategory> listProcessCategory(String tenantId) {
        ProcessCategory query = new ProcessCategory();
        query.setUserAppId(tenantId);
        MessageContext messageContext = itxinfeiClientApperanceTemplate.listProcessCategory(tenantId, query, getCurrentUser());
        if(messageContext.isSuccess()){
            Object result = messageContext.getResult().get("result");
            if(result instanceof com.alibaba.fastjson2.JSONObject){
                com.alibaba.fastjson2.JSONObject j2 = (com.alibaba.fastjson2.JSONObject)result;
                com.alibaba.fastjson2.JSONArray data = j2.getJSONArray("data");
                return data.toJavaList(ProcessCategory.class);
            }else{
                JSONObject j1 = (JSONObject) messageContext.getResult().get("result");
                JSONArray data = j1.getJSONArray("data");
                List<ProcessCategory> list = toJavaList(data,ProcessCategory.class);
                return list;
            }
        }else{
            parseError(messageContext);
        }
        return new ArrayList<>();
    }

    @Override
    public List<ProcessCategory> listFormCategory(String tenantId) {
        ProcessCategory query = new ProcessCategory();
        query.setUserAppId(tenantId);
        MessageContext messageContext = itxinfeiClientApperanceTemplate.listProcessCategory(tenantId, query, getCurrentUser());
        if(messageContext.isSuccess()){
            Object result = messageContext.getResult().get("result");
            if(result instanceof com.alibaba.fastjson2.JSONObject){
                com.alibaba.fastjson2.JSONObject j2 = (com.alibaba.fastjson2.JSONObject)result;
                com.alibaba.fastjson2.JSONArray data = j2.getJSONArray("data");
                return data.toJavaList(ProcessCategory.class);
            }else{
                JSONObject j1 = (JSONObject) messageContext.getResult().get("result");
                JSONArray data = j1.getJSONArray("data");
                List<ProcessCategory> list = toJavaList(data,ProcessCategory.class);
                return list;
            }
        }else{
            parseError(messageContext);
        }
        return new ArrayList<>();
    }

    private void parseError(MessageContext messageContext){
        ConcurrentHashMap<String, Object> error = messageContext.getError();
        if(error.containsKey("msg")){
            throw new WorkflowException((String) messageContext.getError().get("msg"));
        }
    }

    @Override
    public List<ProcessModel> listCategoryProcess(String tenantId, String category){
        ProcessModel query = new ProcessModel();
        query.setUserAppId(tenantId);
        query.setCategory(category);
        MessageContext messageContext = itxinfeiClientApperanceTemplate.listCategoryProcess(tenantId, query, getCurrentUser());
        if(messageContext.isSuccess()){
            Object result = messageContext.getResult().get("result");
            if(result instanceof com.alibaba.fastjson2.JSONObject){
                com.alibaba.fastjson2.JSONObject j2 = (com.alibaba.fastjson2.JSONObject)result;
                com.alibaba.fastjson2.JSONArray data = j2.getJSONArray("data");
                return data.toJavaList(ProcessModel.class);
            }else{
                JSONObject j1 = (JSONObject) messageContext.getResult().get("result");
                JSONArray data = j1.getJSONArray("data");
                return toJavaList(data,ProcessModel.class);
            }
        }else{
            parseError(messageContext);
        }
        return new ArrayList<>();
    }

    @Override
    public JSONObject listApplayProcess(String tenantId, ProcessApplayDto dto) {
        ProcessInstance query = new ProcessInstance();
        BeanUtils.copyProperties(dto,query);
        if(StrUtil.isNotEmpty(dto.getStatus())) {
            query.setStatus(ProcessStatusEnum.valueOf(dto.getStatus()));
        }
        query.setCurrent(dto.getPageNum());
        query.setPageSize(dto.getPageSize());
        MessageContext messageContext = itxinfeiClientApperanceTemplate.listApplayProcess(tenantId, query, getCurrentUser());
        return parseMessageContext(messageContext);
    }

    @Override
    public String startProcess(String tenantId, String id) {
        ProcessDesignModel query = new ProcessDesignModel();
        query.setModelId(id);
        MessageContext messageContext = itxinfeiClientApperanceTemplate.startBisPreProcess(tenantId, query, getCurrentUser());
        if(messageContext.isSuccess()){
            String preProcessInstanceId = ""+messageContext.getResult().get("preProcessInstanceId");
            return preProcessInstanceId;
        }else{
            parseError(messageContext);
        }
        return null;
    }

    @Override
    public JSONObject listHandleProcess(String tenantId, ProcessApplayDto dto) {
        ProcessInstance query = new ProcessInstance();
        BeanUtils.copyProperties(dto,query);
        if(StrUtil.isNotEmpty(dto.getStatus())) {
            query.setStatus(ProcessStatusEnum.valueOf(dto.getStatus()));
        }
        query.setCurrent(dto.getPageNum());
        query.setPageSize(dto.getPageSize());
        MessageContext messageContext = itxinfeiClientApperanceTemplate.listHandleProcess(tenantId, query, getCurrentUser());
        return parseMessageContext(messageContext);
    }

    /**
     * 删除个人申请的流程
     * @param tenantId
     * @param id
     * @return
     */
    @Override
    public JSONObject deleteApplayProcess(String tenantId, String id) {
        ProcessInstance query = new ProcessInstance();
        query.setId(id);
        MessageContext messageContext = itxinfeiClientApperanceTemplate.deleteApplayProcess(tenantId, query, getCurrentUser());
        return parseMessageContext(messageContext);
    }

    @Override
    public JSONObject listCategoryProcess(String tenantId, ProcessApplayDto dto, ModelTypeEnum type) {
        ProcessModel query = new ProcessModel();
        query.setUserAppId(tenantId);
        query.setType(type);
        query.setName(dto.getName());
        query.setCategory(dto.getCategory());
        MessageContext messageContext = itxinfeiClientApperanceTemplate.listCategoryProcess(tenantId, query, getCurrentUser());
        return parseMessageContext(messageContext);
    }

    @Override
    public JSONObject deleteProcessModel(String tenantId, String id) {
        ProcessModel query = new ProcessModel();
        query.setId(id);
        query.setAdminId(currentUserService.getAdminId());
        MessageContext messageContext = itxinfeiClientApperanceTemplate.deleteProcess(tenantId, query, getCurrentUser());
        return parseMessageContext(messageContext);
    }

    @Override
    public JSONObject listProcessInstance(String tenantId, ProcessApplayDto dto) {
        ProcessInstance query = new ProcessInstance();
        BeanUtils.copyProperties(dto,query);
        if(StrUtil.isNotEmpty(dto.getStatus())) {
            query.setStatus(ProcessStatusEnum.valueOf(dto.getStatus()));
        }
        query.setTenantId(tenantId);
        query.setAdminId(currentUserService.getAdminId());
        query.setCurrent(dto.getPageNum());
        query.setPageSize(dto.getPageSize());
        MessageContext messageContext = itxinfeiClientApperanceTemplate.listProcessInstance(tenantId, query, getCurrentUser());
        return parseMessageContext(messageContext);
    }

    @Override
    public JSONObject listForm(String tenantId, ProcessApplayDto dto) {
        ProcessModel query = new ProcessModel();
        query.setUserAppId(tenantId);
        query.setAdminId(currentUserService.getAdminId());
        query.setName(dto.getName());
        query.setCategory(dto.getCategory());
        query.setCurrent(dto.getPageNum());
        query.setPageSize(dto.getPageSize());
        MessageContext messageContext = itxinfeiClientApperanceTemplate.listFormModel(tenantId, query, getCurrentUser());
        return parseMessageContext(messageContext);
    }

    @Override
    public JSONObject deleteProcessInstance(String tenantId, String id) {
        ProcessInstance query = new ProcessInstance();
        query.setId(id);
        query.setTenantId(tenantId);
        query.setAdminId(currentUserService.getAdminId());
        MessageContext messageContext = itxinfeiClientApperanceTemplate.deleteProcessInstance(tenantId, query, getCurrentUser());
        return parseMessageContext(messageContext);
    }

    @Override
    public JSONObject deleteFormModel(String tenantId, String id) {
        ProcessModel query = new ProcessModel();
        query.setId(id);
        query.setAdminId(currentUserService.getAdminId());
        MessageContext messageContext = itxinfeiClientApperanceTemplate.deleteFormModel(tenantId, query, getCurrentUser());
        return parseMessageContext(messageContext);
    }

    /**
     * 解析对象结果
     * @param messageContext
     * @return
     */
    private JSONObject parseMessageContext( MessageContext messageContext ){
        if(messageContext.isSuccess()){
            Object result = messageContext.getResult().get("result");
            if(result instanceof com.alibaba.fastjson2.JSONObject){
                com.alibaba.fastjson2.JSONObject j2 = (com.alibaba.fastjson2.JSONObject)result;
                return JSON.parseObject(JSON.toJSONString(j2));
            }else{
                return (JSONObject)result;
            }
        }else{
            parseError(messageContext);
        }
        return new JSONObject();
    }

    /**
     * 获取当前登录用户信息
     * @return
     */
    private CurrentUser getCurrentUser(){
        return currentUserService.getCurrentUser();
    }

    private <T> List<T> toJavaList(Object object,Class<T> clazz){
        String json = JSON.toJSONString(object);
        return JSON.parseArray(json,clazz);
    }
}
