package com.itxinfei.workflow.form.service.impl;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.WorkflowFormConstants;
import com.itxinfei.workflow.api.client.dto.FormServerDefinitionDTO;
import com.itxinfei.workflow.api.client.form.*;
import com.itxinfei.workflow.common.dtos.Complex;
import com.itxinfei.workflow.common.dtos.PageResponseResult;
import com.itxinfei.workflow.common.enums.SearchFieldTypeEnum;
import com.itxinfei.workflow.common.enums.StatutsType;
import com.itxinfei.workflow.form.autofill.AutoFillManager;
import com.itxinfei.workflow.form.dto.FormDataDTO;
import com.itxinfei.workflow.form.dto.FormDataInfoDTO;
import com.itxinfei.workflow.form.dto.FormDetailDTO;
import com.itxinfei.workflow.form.mapper.*;
import com.itxinfei.workflow.form.mapper.drive.DatabaseDriver;
import com.itxinfei.workflow.form.pojo.*;
import com.itxinfei.workflow.form.service.WorkflowFormModelService;
import com.itxinfei.workflow.form.sql.manage.WorkflowSqlExchangeHandler;
import com.itxinfei.workflow.form.sql.manage.WorkflowSqlExchangeManage;
import com.itxinfei.workflow.form.validate.ValidateManager;
import com.itxinfei.workflow.message.CurrentUser;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sender.form.ArgsValidateMessage;
import com.itxinfei.workflow.message.sender.form.CreateFormDefinitionMessage;
import com.itxinfei.workflow.message.sender.form.FormDataListMessage;
import com.itxinfei.workflow.message.sender.form.FormSubmitDataMessage;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;

import static com.itxinfei.workflow.form.sql.enums.FunctionEnum.ALTER;
import static com.itxinfei.workflow.form.sql.enums.FunctionEnum.CREATE;

/*
 * @author itxinfei（心飞为你飞）
 * @description 对表单进行增删改查
 * @date 2023/6/26 14:40
 * @version 1.0
 **/
@Service
@Transactional
@Slf4j
public class WorkflowFormModelServiceImpl implements WorkflowFormModelService {

    @Autowired
    private WorkflowFormModelMapper itxinfeiFormModelMapper;
    @Autowired
    private WorkflowFormBytearrayMapper itxinfeiFormBytearrayMapper;
    @Autowired
    private WorkflowFormTablesMapper itxinfeiFormTablesMapper;
    @Autowired
    private WorkflowFormTableFieldsMapper itxinfeiFormTableFieldsMapper;
    @Autowired
    private DatabaseDriver databaseDriver;
    @Autowired
    private DynamicTableMapper dynamicTableMapper;


    /**
     * 保存数据
     * @param message
     * @param messageContext
     */
    @Override
    public void saveFormDefinition(CreateFormDefinitionMessage message, MessageContext messageContext) {
        CreateFormDefinition createFormDefinition = message.getPalyload();
        String tenantId = createFormDefinition.getUserAppId();
        if(StrUtil.isEmpty(tenantId)){
            tenantId = message.getMessageAuth().getTenant();
        }
        String id = createFormDefinition.getId();
        if(StrUtil.isNotEmpty(id)){
            doUpdateAction(createFormDefinition,messageContext,tenantId);
        }else{
            doAddAction(createFormDefinition,messageContext,tenantId);
        }
    }

    /**
     * 查询表单数据
     * @param formDefinition
     * @param messageContext
     * @return
     */
    @Override
    public void queryForm(GetFormDefinition formDefinition, MessageContext messageContext) {
        List<WorkflowFormModel> itxinfeiFormModels = queryByGetFormDefinition(formDefinition);
        if(itxinfeiFormModels!=null){
            List<FormDefinition> definitions = itxinfeiFormModels.stream().map(model -> {
                FormDefinition definition = new FormDefinition();
                definition.setId(model.getId());
                definition.setName(model.getName());
                WorkflowFormBytearray modelJson = itxinfeiFormBytearrayMapper.getModelJson(model.getId(), WorkflowFormConstants.FORM_CONFIG_JSON);
                if (modelJson != null) {
                    definition.setContext(modelJson.getContent());
                }
                return definition;
            }).collect(Collectors.toList());
            messageContext.addResultAndCount("res",definitions);
        }else{
            itxinfeiFormModels =  new ArrayList<>();
            messageContext.addResultAndCount("res",itxinfeiFormModels);
        }
    }

    /**
     * 查询表单数据
     * @param formDefinition
     * @param messageContext
     * @return
     */
    @Override
    public List<FormServerDefinitionDTO>  queryFormInfo(GetFormDefinition formDefinition, MessageContext messageContext) {
        List<WorkflowFormModel> itxinfeiFormModels = queryByGetFormDefinition(formDefinition);
        if(itxinfeiFormModels!=null){
            return itxinfeiFormModels.stream().map(model -> {
                FormServerDefinitionDTO definition = new FormServerDefinitionDTO();
                definition.setId(model.getId());
                definition.setName(model.getName());
                definition.setFields(itxinfeiFormTableFieldsMapper.listByModelIdForProcessConfig(model.getId()));
                return definition;
            }).collect(Collectors.toList());
        }else{
            return   new ArrayList<>();
        }
    }

    /**
     * 提交表单数据
     * @param params
     * @param messageContext
     */
    @Override
    public void submitFormData(FormSubmitDataMessage params, MessageContext messageContext) throws Exception {
        FormSubmitData formSubmitData = params.getPalyload();
        String formId = formSubmitData.getFormId();
        WorkflowFormBytearray itxinfeiFormBytearray = itxinfeiFormBytearrayMapper.getModelJson(formId, WorkflowFormConstants.FORM_CONFIG_JSON);
        List<WorkflowFormTables> itxinfeiFormTables = itxinfeiFormTablesMapper.listByModelId(formId);
        WorkflowFormTables mainTable = findWorkflowFormTables(itxinfeiFormTables, WorkflowFormConstants.FORM_MAIN_TABLE_FLAG);
        List<Complex<String,List>> sqls = new ArrayList<>();
        String dataId = formSubmitData.getDataId();
        // 1、如果没有主数据，则插入一条数据————————新增和修改都是对字段进行修改
        if(StrUtil.isEmpty(formSubmitData.getDataId())){
            dataId = UUID.randomUUID().toString();
            buildInsertSql(params.getMessageAuth().getCurrentUser(),mainTable,dataId,"",sqls);
        }
        // 2、查询所有字段信息
        List<WorkflowFormTableFields> fields = itxinfeiFormTableFieldsMapper.listByModelId(formId);
        // 3、转换流程表单配置
        Map<String,Map<String,String>> processConfig = new HashMap<>();
        if(formSubmitData.getFormConfig()!=null) {
            for (FormConfigDTO formConfigDTO : formSubmitData.getFormConfig()) {
                Map<String, String> config = processConfig.getOrDefault(formConfigDTO.getId(), new HashMap<>());
                for (FormConfigFieldDTO field : formConfigDTO.getFields()) {
                    config.put(field.getFieldName(), field.getType());
                }
                processConfig.put(formConfigDTO.getId(), config);
            }
        }
        // 3、每个字段的配置，打平后的数据，用于数据校验
        Map<String, JSONObject> fieldConfig = parseJsonToMap(itxinfeiFormBytearray.getContent());
        // 4、记录验证过程中的错误
        Map<String, String> errorMessage = new HashMap<>();
        List<FormPageDTO> formData = formSubmitData.getFormData();
        for (FormPageDTO formDatum : formData) {
            parseAndSaveData(params.getMessageAuth().getCurrentUser(),
                    mainTable,
                    errorMessage,
                    fields,
                    fieldConfig,processConfig,
                    formDatum.getData(),
                    sqls,
                    dataId,formSubmitData.isDraft());
        }
        // 5、校验错误结果
        if(errorMessage.size()>0){
            messageContext.addError("result",errorMessage);
            return;
        }
        // 6、执行过程中所有的sql
        databaseDriver.executeSql(sqls);
        messageContext.addResultAndCount("result",dataId);// 返回主ID
    }

    /**
     * 把控件配置数据打平
     * @param json
     */
    public Map<String,JSONObject> parseJsonToMap(String json){
        Map<String,JSONObject> fieldConfig = new HashMap<>();
        JSONObject jsonObject = JSON.parseObject(json);
        JSONArray formDatas = jsonObject.getJSONArray("formData");
        parseFormData(formDatas,fieldConfig);
        return fieldConfig;
    }

    /**
     * 递归提取控件的配置
     * @param formDatas
     * @param map
     */
    private void parseFormData(JSONArray formDatas,Map<String,JSONObject> map){
        if(formDatas!=null){
            for (int i = 0; i < formDatas.size(); i++) {
                JSONObject page = formDatas.getJSONObject(i);
                JSONArray datas = page.getJSONArray("data");
                for (int j = 0; j < datas.size(); j++) {
                    JSONObject field = datas.getJSONObject(j);
                    map.put(field.getString("id"),field);
                    if(field.containsKey("formData")){
                        JSONArray formData = field.getJSONArray("formData");
                        parseFormData(formData,map);
                    }
                }
            }
        }
    }

    /**
     * 插入一条新数据
     * @param currentUser
     * @param mainTable
     * @param dataId
     * @param sqls
     */
    private void buildInsertSql(CurrentUser currentUser,WorkflowFormTables mainTable, String dataId,String parentId, List<Complex<String,List>> sqls) {
        String sql = String.format("insert into `%s` (`id`,`parent_id`) values (?,?);",mainTable.getTablePhysicalName(),parentId);
        sqls.add(new Complex<>(sql,Arrays.asList(dataId,parentId)));
        sql = String.format("update `%s` set `%s`=? where id=? ;",mainTable.getTablePhysicalName(),"user_id");
        sqls.add(new Complex<>(sql,Arrays.asList(currentUser.getUserId(),dataId)));
    }

    /**
     * 解析提交的字段数据，并进行更新
     * @param currentUser   当前登录用户——透传
     * @param mainTable 当前操作的表
     * @param errorMessage  校验有错误的信息——透传
     * @param fields    当前模型所有字段信息（包括子表）——透传
     * @param fieldConfig   当前模型所有字段打平后的字段配置——透传
     * @param processConfig 流程中配置——透传
     * @param data  当前提交的数据
     * @param sqls  记录需要更新的sql——透传
     * @param dataId    当前数据的id
     * @param draft    是否保存为草稿
     */
    private void parseAndSaveData(CurrentUser currentUser,
                                  WorkflowFormTables mainTable,
                                  Map<String, String> errorMessage,
                                  List<WorkflowFormTableFields> fields,
                                  Map<String, JSONObject> fieldConfig,
                                  Map<String,Map<String,String>> processConfig,
                                  Map<String, Object> data,
                                  List<Complex<String,List>> sqls,
                                  String dataId,
                                  Boolean draft) {
        for (String key : data.keySet()) {
            if(errorMessage.size()>0){// 如果存在错误就不继续校验
                return;
            }
            WorkflowFormTableFields itxinfeiFormTableFields = findWorkflowFormTableFields(fields, key);
            Object object = data.get(key);
            // 处理一下 多选的值保存问题，多选也是一个数组,把数组的值转成逗号拼接的值
            if(object instanceof JSONArray){
                JSONArray arrys = (JSONArray)object;
                if(arrys.size()>0){
                    Object tempObject = arrys.get(0);
                    if(tempObject instanceof String || tempObject instanceof Integer || tempObject instanceof Long){
                        object = WorkflowFormConstants.JSON_PRIFEX+JSON.toJSONString(arrys);
                    }
                }
            }
            // 如果不是基本类型的数据数组，则为子表单
            if(object instanceof JSONArray){// 子表单需要递归
                if(itxinfeiFormTableFields!=null){
                    WorkflowFormTables subTable = itxinfeiFormTablesMapper.selectSubTableByParentIdAndFieldId(itxinfeiFormTableFields.getTableId(),itxinfeiFormTableFields.getControlId());
                    if(subTable!=null){
                        JSONArray arrays = (JSONArray)object;
                        // 删除子表中的数据，以便插入新的数据
                        String sql = String.format("delete from `%s` where parent_id=? ;",subTable.getTablePhysicalName());
                        sqls.add(new Complex<>(sql,Arrays.asList(dataId)));
                        // 循环解析每条数据
                        for (int i = 0; i < arrays.size(); i++) {
                            JSONObject jsonObject = arrays.getJSONObject(i);
                            String subDataId = jsonObject.getString("id");
                            if(StrUtil.isEmpty(subDataId)){
                                subDataId = UUID.randomUUID().toString();
                                buildInsertSql(currentUser,subTable,subDataId,dataId,sqls);
                            }
                            parseAndSaveData(currentUser,subTable,errorMessage,fields,fieldConfig,processConfig,jsonObject,sqls,subDataId,draft);
                        }
                    }
                }
            }else{
                if(itxinfeiFormTableFields!=null){
                    // 计算自动填充
                    object = checkAutoFill(itxinfeiFormTableFields, object, currentUser);
                    // 计算是否需要更新——依据流程中的配置
                    boolean isUpdate = draft || checkFormConfig(itxinfeiFormTableFields,processConfig);
                    if(isUpdate){
                        // 计算基本校验
                        boolean isValidate = draft || checkInputData(fieldConfig,errorMessage,mainTable,dataId,itxinfeiFormTableFields,object);
                        if(isValidate){
                            // 添加修改计划
                            String sql = String.format("update `%s` set `%s`=? where id=? ;",mainTable.getTablePhysicalName(),itxinfeiFormTableFields.getPhysicalName());
                            sqls.add(new Complex<>(sql,Arrays.asList(object,dataId)));
                        }
                    }
                }
            }
        }
    }

    /**
     * 自动填充字段值
     * @param itxinfeiFormTableFields
     * @param object
     * @param currentUser
     * @return
     */
    private Object checkAutoFill(WorkflowFormTableFields itxinfeiFormTableFields, Object object, CurrentUser currentUser){
        if( StrUtil.isNotEmpty(itxinfeiFormTableFields.getAutoFillType())) {
            if (object == null || StrUtil.isEmpty("" + object)) {
                boolean bool = AutoFillManager.canAutoFill(itxinfeiFormTableFields.getAutoFillType());
                if(bool){
                    String newValue = AutoFillManager.autoFill(itxinfeiFormTableFields.getAutoFillType(), currentUser);
                    if(StrUtil.isNotEmpty(newValue)){
                        return newValue;
                    }
                }else{
                    throw new RuntimeException("不支持的自动填充类型");
                }
            }
        }
        return object;
    }

    /**
     * 校验字段的基本信息
     * @param fieldConfig
     * @param errorMessage 错误信息
     * @param itxinfeiFormTableFields
     * @param object
     * @return
     */
    private boolean checkInputData(Map<String, JSONObject> fieldConfig,
                                   Map<String, String> errorMessage,
                                   WorkflowFormTables mainTable,
                                   String dataId,
                                   WorkflowFormTableFields itxinfeiFormTableFields,
                                   Object object) {
        JSONObject config = fieldConfig.get(itxinfeiFormTableFields.getControlId());
        if(config!=null){
            String lab = config.getString("lab");
            String type = config.getString("type");
            JSONObject data = config.getJSONObject("data");
            if(data!=null){
                if(data.containsKey("isMust")&&data.getBoolean("isMust")){//验证必填项目
                    if(StrUtil.isBlank(object+"")){
                        errorMessage.put(itxinfeiFormTableFields.getId(), String.format("%s是必填项目",lab));
                        return false;
                    }
                }
                if(ValidateManager.canValidate(type)){// 格式验证
                    ArgsValidated argsValidated = ArgsValidated.builder()
                            .args(object == null ? "" : object.toString())
                            .modelId(mainTable.getModelId())
                            .dataId(dataId)
                            .filedId(itxinfeiFormTableFields.getId())
                            .type(type).build();
                    boolean validate = ValidateManager.validate(type, argsValidated);
                    if(!validate){
                        errorMessage.put(itxinfeiFormTableFields.getId(), String.format("%s格式验证失败",lab));
                        return false;
                    }
                }
                if(data.containsKey("isOnly")&&data.getBoolean("isOnly")){// 唯一性验证
                    if(StrUtil.isNotEmpty(object+"")) {
                        String sql = String.format("select count(1) from %s where id<>'%s' and `%s`='%s'",
                                mainTable.getTablePhysicalName(),
                                dataId,
                                itxinfeiFormTableFields.getPhysicalName(),
                                object
                        );
                        int count = databaseDriver.selectCountSql(sql);
                        if(count>0){
                            errorMessage.put(itxinfeiFormTableFields.getId(), String.format("%s不唯一，请修改",lab));
                            return false;
                        }
                    }else{
                        errorMessage.put(itxinfeiFormTableFields.getId(), String.format("%s需要唯一检查，不能为空",lab));
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * 校验字段是否需要保存，此配置是在流程中设计的
     * 只有配置为edit的字段才进行保存
     * @param itxinfeiFormTableFields
     * @return
     */
    private boolean checkFormConfig(WorkflowFormTableFields itxinfeiFormTableFields, Map<String,Map<String,String>> processConfig) {
        Map<String, String> map = processConfig.get(itxinfeiFormTableFields.getModelId());
        if(map!=null){
            String str = map.get(itxinfeiFormTableFields.getControlId());
            return "edit".equalsIgnoreCase(str);
        }
        // 默认可以保存
        return true;
    }

    /**
     * 查询表单
     * @param formDefinition
     * @return
     */
    private List<WorkflowFormModel> queryByGetFormDefinition(GetFormDefinition formDefinition){
        LambdaQueryWrapper<WorkflowFormModel> wrapper = Wrappers.lambdaQuery();
        int count = 0;
        if(formDefinition!=null){
            if(StrUtil.isNotEmpty(formDefinition.getIds())){
                count++;
                wrapper.in(WorkflowFormModel::getId,formDefinition.getIds());
            }
            if(StrUtil.isNotEmpty(formDefinition.getQuery())){
                count++;
                wrapper.like(WorkflowFormModel::getName,formDefinition.getQuery());
            }
        }
        if(StrUtil.isNotEmpty(formDefinition.getTenantId())) {
            wrapper.eq(WorkflowFormModel::getTenantId, formDefinition.getTenantId());
        }
        wrapper.orderByDesc(WorkflowFormModel::getCreatedTime);
        Page<WorkflowFormModel> page = Page.of(0,10);// 设置最多10条
        page = itxinfeiFormModelMapper.selectPage(page, count>0?wrapper:null);
        return page.getRecords();
    }

    /**
     * 修改设置
     * @param createFormDefinition
     * @param messageContext
     * @param tenantId
     */
    private void doUpdateAction(CreateFormDefinition createFormDefinition, MessageContext messageContext, String tenantId) {
        WorkflowFormModel itxinfeiFormModel = itxinfeiFormModelMapper.selectById(createFormDefinition.getId());
        if(itxinfeiFormModel!=null){
            if(tenantId.equalsIgnoreCase(itxinfeiFormModel.getTenantId())){
                // 更新基本信息
                WorkflowFormModel model = new WorkflowFormModel();
                BeanUtils.copyProperties(createFormDefinition,model);
                DocumentContext documentContext = JsonPath.parse(createFormDefinition.getFormDetail());
                if(StrUtil.isEmpty(model.getName())){
                    model.setName(documentContext.read("$.baseFormData.formTitle"));
                }
                if(StrUtil.isEmpty(model.getCategory())){
                    model.setCategory(""+documentContext.read("$.baseFormData.groupId"));
                }
                model.setStatus(StatutsType.ENABLE.getCode());
                model.setCreatedTime(null);
                model.setTenantId(null);
                model.setId(itxinfeiFormModel.getId());
                itxinfeiFormModelMapper.updateById(model);
                // 更新配置json
                WorkflowFormBytearray itxinfeiFormBytearray = itxinfeiFormBytearrayMapper.getModelJson(model.getId(), WorkflowFormConstants.FORM_CONFIG_JSON);
                if(itxinfeiFormBytearray==null){
                    itxinfeiFormBytearray = createWorkflowFormBytearray(itxinfeiFormModel, createFormDefinition.getFormDetail());
                }else{
                    itxinfeiFormBytearray.setRev(itxinfeiFormBytearray.getRev()+1);
                    itxinfeiFormBytearray.setContent(createFormDefinition.getFormDetail());
                    itxinfeiFormBytearrayMapper.updateById(itxinfeiFormBytearray);
                }
                // 3、解析数据并生成表
                parseJsonAndSave(itxinfeiFormModel,itxinfeiFormBytearray,messageContext,tenantId);
                messageContext.addResultAndCount("msg","保存成功");
            }else{
                messageContext.addError("msg","无权限修改");
            }
        }else{
            messageContext.addError("msg","修改的模型不存在");
        }
    }

    /**
     * 新增设计
     * @param createFormDefinition
     * @param messageContext
     */
    private void doAddAction(CreateFormDefinition createFormDefinition, MessageContext messageContext,String tenantId) {
        // 1、保存数据
        WorkflowFormModel itxinfeiFormModel = new WorkflowFormModel();
        BeanUtils.copyProperties(createFormDefinition,itxinfeiFormModel);
        DocumentContext documentContext = JsonPath.parse(createFormDefinition.getFormDetail());
        if(StrUtil.isEmpty(itxinfeiFormModel.getName())){
            itxinfeiFormModel.setName(documentContext.read("$.baseFormData.formTitle"));
        }
        if(StrUtil.isEmpty(itxinfeiFormModel.getCategory())){
            itxinfeiFormModel.setCategory(""+documentContext.read("$.baseFormData.groupId"));
        }
        if (StrUtil.isEmpty(itxinfeiFormModel.getVersion())) {
            itxinfeiFormModel.setVersion("1.0.0");
        }
        itxinfeiFormModel.setStatus(StatutsType.ENABLE.getCode());
        itxinfeiFormModel.setCreatedTime(new Date());
        itxinfeiFormModel.setTenantId(tenantId);
        itxinfeiFormModelMapper.insert(itxinfeiFormModel);
        // 2、保存配置数据
        WorkflowFormBytearray itxinfeiFormBytearray = createWorkflowFormBytearray(itxinfeiFormModel, createFormDefinition.getFormDetail());
        // 3、解析数据并生成表
        parseJsonAndSave(itxinfeiFormModel,itxinfeiFormBytearray,messageContext,tenantId);
        messageContext.addResultAndCount("msg","保存成功");
    }

    /**
     * 创建配置数据
     * @param itxinfeiFormModel
     */
    private WorkflowFormBytearray createWorkflowFormBytearray(WorkflowFormModel itxinfeiFormModel,String content){
        WorkflowFormBytearray itxinfeiFormBytearray = new WorkflowFormBytearray();
        itxinfeiFormBytearray.setName(WorkflowFormConstants.FORM_CONFIG_JSON);
        itxinfeiFormBytearray.setRev(0);
        itxinfeiFormBytearray.setDataId(itxinfeiFormModel.getId());
        itxinfeiFormBytearray.setContent(content);
        itxinfeiFormBytearrayMapper.insert(itxinfeiFormBytearray);
        return itxinfeiFormBytearray;
    }

    /**
     * 解析JSON并创建表和记录字段信息
     * @param itxinfeiFormModel
     * @param itxinfeiFormBytearray
     * @param messageContext
     * @param tenantId
     */
    private void parseJsonAndSave(WorkflowFormModel itxinfeiFormModel,WorkflowFormBytearray itxinfeiFormBytearray,MessageContext messageContext,String tenantId){
        FormDetailDTO baseFromDataDTO = JSON.parseObject(itxinfeiFormBytearray.getContent(), FormDetailDTO.class);
        // 生成主表
        List<WorkflowFormTables> itxinfeiFormTables = itxinfeiFormTablesMapper.listByModelId(itxinfeiFormModel.getId());
        List<WorkflowFormTables> useTables = new ArrayList<>();// 使用过的表
        WorkflowFormTables mainTables = createTable(useTables,itxinfeiFormModel,itxinfeiFormTables,WorkflowFormConstants.FORM_MAIN_TABLE_FLAG,null,null);
        // 递归给主表添加字段
        List<FormDataInfoDTO> tempList = new ArrayList<>();
        for (FormDataDTO page : baseFromDataDTO.getFormData()) {
            tempList.addAll(page.getData());
        }
        addFileds(useTables,itxinfeiFormModel,itxinfeiFormTables,mainTables, tempList,0);
        // 标识无效的表
        // 标识无效的字段
        for (WorkflowFormTables tempT : useTables) {
            itxinfeiFormTables.remove(tempT);
        }
        for (WorkflowFormTables itxinfeiFormTable : itxinfeiFormTables) {
            itxinfeiFormTable.setStatus(StatutsType.DISABLE.getCode());
            itxinfeiFormTablesMapper.updateById(itxinfeiFormTable);
        }
    }

    /**
     * 递归增加字段
     * @param mainTables
     * @param formData
     */
    private void addFileds(List<WorkflowFormTables> useTables,WorkflowFormModel itxinfeiFormModel,List<WorkflowFormTables> itxinfeiFormTables,WorkflowFormTables mainTables,List<FormDataInfoDTO> formData,int level) {
        List<WorkflowFormTableFields> itxinfeiFormTableFieldsList = itxinfeiFormTableFieldsMapper.listByTableId(mainTables.getId());
        List<WorkflowFormTableFields> tempFields = new ArrayList<>();
        for (FormDataInfoDTO field : formData) {
            // 插入或更新
            WorkflowFormTableFields itxinfeiFormTableFields = findWorkflowFormTableFields(itxinfeiFormTableFieldsList, field.getId());
            String title = field.getTitle();
            if(field.getData()!=null&&StrUtil.isNotEmpty(field.getData().getTitle())){
                title = field.getData().getTitle();
            }
            if(itxinfeiFormTableFields==null){
                itxinfeiFormTableFields = new WorkflowFormTableFields();
                itxinfeiFormTableFields.setLevel(level);
                itxinfeiFormTableFields.setStatus(StatutsType.ENABLE.getCode());
                itxinfeiFormTableFields.setTableId(mainTables.getId());
                itxinfeiFormTableFields.setFieldType(field.getType());
                itxinfeiFormTableFields.setFieldName(title);
                itxinfeiFormTableFields.setSearchDisplay("input".equals(field.getType()));
                itxinfeiFormTableFields.setSearchType(SearchFieldTypeEnum.LIKE);
                itxinfeiFormTableFields.setCreatedTime(new Date());
                itxinfeiFormTableFields.setListDisplay(true);
                itxinfeiFormTableFields.setPhysicalName(genFieldName(field.getId()));
                itxinfeiFormTableFields.setControlId(field.getId());
                itxinfeiFormTableFields.setModelId(itxinfeiFormModel.getId());
                if(field.getData()!=null){
                    itxinfeiFormTableFields.setIsOnly(field.getData().getOnlyFlag());
                    itxinfeiFormTableFields.setSearchType(field.getData().getSearchType());
                    itxinfeiFormTableFields.setListDisplay(field.getData().getListDisplay());
                    itxinfeiFormTableFields.setSearchDisplay(field.getData().getSearchDisplay());
                }
                itxinfeiFormTableFieldsMapper.insert(itxinfeiFormTableFields);
                createTablePhysicalField(mainTables,itxinfeiFormTableFields);
            }else{
                if(field.getData()!=null){
                    itxinfeiFormTableFields.setSearchType(field.getData().getSearchType());
                    itxinfeiFormTableFields.setListDisplay(field.getData().getListDisplay());
                    itxinfeiFormTableFields.setSearchDisplay(field.getData().getSearchDisplay());
                    itxinfeiFormTableFields.setIsOnly(field.getData().getOnlyFlag());
                }
                itxinfeiFormTableFields.setStatus(StatutsType.ENABLE.getCode());
                itxinfeiFormTableFields.setFieldType(field.getType());
                itxinfeiFormTableFields.setFieldName(title);
                itxinfeiFormTableFieldsMapper.updateById(itxinfeiFormTableFields);
                tempFields.add(itxinfeiFormTableFields);
            }
            // 检查是否需要递归
            FormDataInfoDTO data = field.getData();
            if(data!=null){
                List<FormDataInfoDTO> tempData = data.getFormData();
                if (tempData != null && tempData.size() > 0) {
                    WorkflowFormTables subTables = createTable(useTables, itxinfeiFormModel, itxinfeiFormTables, field.getId(), mainTables, field);
                    addFileds(useTables, itxinfeiFormModel, itxinfeiFormTables, subTables, tempData, level + 1);
                }
            }
        }
        // 标识无效的字段
        for (WorkflowFormTableFields tempField : tempFields) {
            itxinfeiFormTableFieldsList.remove(tempField);
        }
        for (WorkflowFormTableFields itxinfeiFormTableFields : itxinfeiFormTableFieldsList) {
            itxinfeiFormTableFields.setStatus(StatutsType.DISABLE.getCode());
            itxinfeiFormTableFieldsMapper.updateById(itxinfeiFormTableFields);
        }
    }

    /**
     * 判断是否存在表，如果不存在则自动创建一张表
     * @param itxinfeiFormModel
     * @param itxinfeiFormTables
     * @param key
     * @return
     */
    private WorkflowFormTables createTable(List<WorkflowFormTables> useTables,WorkflowFormModel itxinfeiFormModel,List<WorkflowFormTables> itxinfeiFormTables,String key,WorkflowFormTables parentTable,FormDataInfoDTO field){
        WorkflowFormTables mainTables = findWorkflowFormTables(itxinfeiFormTables,key);
        if(mainTables==null){
            mainTables = new WorkflowFormTables();
            mainTables.setCreatedTime(new Date());
            mainTables.setFlag(key);
            mainTables.setTableName(itxinfeiFormModel.getName());
            mainTables.setTablePhysicalName(genTableName());
            mainTables.setModelId(itxinfeiFormModel.getId());
            if(parentTable!=null){
                mainTables.setParentId(parentTable.getId());
            }
            if(field!=null){
                mainTables.setFieldId(field.getId());
            }
            itxinfeiFormTablesMapper.insert(mainTables);
            createTablePhysical(itxinfeiFormModel,mainTables);
        }else{
            useTables.add(mainTables);
        }
        return mainTables;
    }

    /**
     * 创建物理表
     * @param itxinfeiFormModel
     * @param mainTables
     */
    private void createTablePhysical(WorkflowFormModel itxinfeiFormModel,WorkflowFormTables mainTables) {
        FormDetailPojo formDetailPojo = new FormDetailPojo();
        formDetailPojo.setModelId(itxinfeiFormModel.getId());
        formDetailPojo.setId(mainTables.getId());
        formDetailPojo.setFields(new ArrayList<>());
        formDetailPojo.setTableName(mainTables.getTablePhysicalName());
        WorkflowSqlExchangeHandler sqlExchangeHandler = WorkflowSqlExchangeManage.getSqlExchangeHandler(CREATE);
        String createSql = sqlExchangeHandler.exchangeSql(formDetailPojo);
        log.info("往表单的主表执行插入的检表语句为：{}", createSql);
        databaseDriver.executeSql(createSql);
    }

    /**
     * 创建物理表
     * @param mainTables
     * @param itxinfeiFormTableFields
     */
    private void createTablePhysicalField(WorkflowFormTables mainTables,WorkflowFormTableFields itxinfeiFormTableFields) {
        FormDetailPojo formDetailPojo = new FormDetailPojo();
        formDetailPojo.setFields(Arrays.asList(itxinfeiFormTableFields));
        formDetailPojo.setTableName(mainTables.getTablePhysicalName());
        WorkflowSqlExchangeHandler sqlExchangeHandler = WorkflowSqlExchangeManage.getSqlExchangeHandler(ALTER);
        String createSql = sqlExchangeHandler.exchangeSql(formDetailPojo);
        log.info("往表单的主表执行插入的检表语句为：{}", createSql);
        databaseDriver.executeSql(createSql);
    }

    private String genFieldName(String id){
        return String.format("hf_%s",id);
    }

    private String genTableName(){
        return String.format("hf_%s",System.currentTimeMillis());
    }

    /**
     * 查找字段标识
     * @param itxinfeiFormTables
     * @param key
     * @return
     */
    public WorkflowFormTableFields findWorkflowFormTableFields(List<WorkflowFormTableFields> itxinfeiFormTables,String key ){
        for (WorkflowFormTableFields itxinfeiFormTable : itxinfeiFormTables) {
            if(key.equals(itxinfeiFormTable.getControlId())){
                return itxinfeiFormTable;
            }
        }
        return null;
    }

    /**
     * 提供的通用验证接口
     * @param params
     * @param messageContext
     */
    @Override
    public void argsValidated(ArgsValidateMessage params, MessageContext messageContext) {
        ArgsValidated palyload = params.getPalyload();
        if(ValidateManager.canValidate(palyload.getType())){
            boolean validate = ValidateManager.validate(palyload.getType(), palyload);
            messageContext.addError("result",validate);
        }else{
            messageContext.addError("msg","不支持的验证类型");
        }
    }

    /**
     * 获取一条表单的数据
     * @param params
     * @param messageContext
     */
    @Override
    public void queryFormData(FormSubmitDataMessage params, MessageContext messageContext) {
        FormSubmitData palyload = params.getPalyload();
        WorkflowFormModel itxinfeiFormModel = itxinfeiFormModelMapper.selectById(palyload.getFormId());
        if(itxinfeiFormModel!=null){
            List<WorkflowFormTables> itxinfeiFormTables = itxinfeiFormTablesMapper.listByModelId(itxinfeiFormModel.getId());
            List<WorkflowFormTableFields> fields = itxinfeiFormTableFieldsMapper.listByModelId(itxinfeiFormModel.getId());
            Map<String, Map<String, String>> tableFieldMapping = fields.stream().collect(Collectors.groupingBy(WorkflowFormTableFields::getTableId, Collectors.toMap(WorkflowFormTableFields::getPhysicalName, WorkflowFormTableFields::getControlId)));
            if(itxinfeiFormTables!=null){
                WorkflowFormTables mainTable = findWorkflowFormTables(itxinfeiFormTables, WorkflowFormConstants.FORM_MAIN_TABLE_FLAG);
                Map map = dynamicTableMapper.listTableDataById(mainTable, palyload.getDataId());
                if( map==null ){ // 如果没有数据则进行自动填充
                    map = new HashMap();
                }
                Map<String, Object> data = mapToResult(tableFieldMapping, map, mainTable.getId());
                findSubTableData(mainTable,data,tableFieldMapping,itxinfeiFormTables);
                messageContext.addResultAndCount("result",data);
            }else{
                messageContext.addError("msg","未找到对应的表单存储表信息");
            }
        }else{
            messageContext.addError("msg","未找到对应的表单");
        }
    }

    @Override
    public void deleteByModelId(String modelId) {
        itxinfeiFormModelMapper.deleteById(modelId);
        itxinfeiFormBytearrayMapper.deleteByDataId(modelId);

        // 删除表
        List<WorkflowFormTables> itxinfeiFormTables = itxinfeiFormTablesMapper.listByModelId(modelId);
        itxinfeiFormTablesMapper.deleteByModelId(modelId);

        // 删除字段信息
        itxinfeiFormTableFieldsMapper.deleteByModelId(modelId);

        // 删除物理表
        if(itxinfeiFormTables!=null){
            for (WorkflowFormTables itxinfeiFormTable : itxinfeiFormTables) {
                String sql = String.format("drop table `%s`",itxinfeiFormTable.getTablePhysicalName());
                databaseDriver.executeSql(sql);
            }
        }
    }

    /**
     * 递归找到相关的数据
     * @param formDefinition
     * @param messageContext
     */
    @Override
    public void queryFormField(GetFormDefinition formDefinition, MessageContext messageContext) {
        List<WorkflowFormModel> itxinfeiFormModels = queryByGetFormDefinition(formDefinition);
        if(itxinfeiFormModels!=null){
            for (WorkflowFormModel itxinfeiFormModel : itxinfeiFormModels) {
                List<WorkflowFormTables> itxinfeiFormTables = itxinfeiFormTablesMapper.listByModelId(itxinfeiFormModel.getId());
                WorkflowFormTables mainTable = findWorkflowFormTables(itxinfeiFormTables, WorkflowFormConstants.FORM_MAIN_TABLE_FLAG);
                List<WorkflowFormTableFields> fields = itxinfeiFormTableFieldsMapper.listByTableId(mainTable.getId());
                mainTable.setFields(fields);
                mainTable.setTablePhysicalName("");
                setTableChild(mainTable,itxinfeiFormTables);
                messageContext.addResultAndCount("result",mainTable);
            }
            if(itxinfeiFormModels.size()==0){
                messageContext.addError("msg","未找到对应表单");
            }
        }else{
            messageContext.addError("msg","未找到对应表单");
        }
    }

    /**
     * 把一条数据复制一行
     * @param formId
     * @param oldDataId
     * @param newDataId
     */
    @Override
    public void copyFormData(String formId, String oldDataId, String newDataId) {
        List<WorkflowFormTables> itxinfeiFormTables = itxinfeiFormTablesMapper.listByModelId(formId);
        WorkflowFormTables mainTable = findWorkflowFormTables(itxinfeiFormTables, WorkflowFormConstants.FORM_MAIN_TABLE_FLAG);
        List<WorkflowFormTableFields> fields = itxinfeiFormTableFieldsMapper.listByTableId(mainTable.getId());
        String parentId = "";// 父数据ID
        dynamicTableMapper.copyRowData(mainTable,fields, oldDataId, newDataId,parentId);
        copySubTableData(mainTable,oldDataId,newDataId,itxinfeiFormTables);
    }

    @Override
    public void queryAutoFillData(FormSubmitDataMessage params, MessageContext messageContext) {
        FormSubmitData palyload = params.getPalyload();
        WorkflowFormModel itxinfeiFormModel = itxinfeiFormModelMapper.selectById(palyload.getFormId());
        if(itxinfeiFormModel!=null){
            WorkflowFormTableFields field = itxinfeiFormTableFieldsMapper.getByModelIdAndFieldId(itxinfeiFormModel.getId(),palyload.getControlId());
            if(field!=null){
                Object temp = checkAutoFill(field, null, params.getMessageAuth().getCurrentUser());
                if(temp==null){
                    temp = "";
                }
                messageContext.addResultAndCount("result",temp);
            }else{
                messageContext.addError("msg","未找到对应的表单字段信息");
            }
        }else{
            messageContext.addError("msg","未找到对应的表单");
        }
    }

    /**
     * 拷贝子表的数据
     * @param mainTable
     * @param parentOldDataId
     * @param parentNewDataId
     * @param itxinfeiFormTables
     */
    private void copySubTableData(WorkflowFormTables mainTable, String parentOldDataId, String parentNewDataId, List<WorkflowFormTables> itxinfeiFormTables) {
        for (WorkflowFormTables itxinfeiFormTable : itxinfeiFormTables) {
            if(mainTable.getId().equals(itxinfeiFormTable.getParentId())){
                List<WorkflowFormTableFields> fields = itxinfeiFormTableFieldsMapper.listByTableId(itxinfeiFormTable.getId());
                List<Map> results = dynamicTableMapper.listTableDataByParentId(itxinfeiFormTable, parentOldDataId);
                if(results!=null){
                    for (Map result : results) {
                        String oldDataId = (String) result.get("id");
                        String newDataId = UUID.randomUUID().toString();
                        dynamicTableMapper.copyRowData(itxinfeiFormTable,fields, oldDataId,newDataId,parentNewDataId);
                        copySubTableData(itxinfeiFormTable,oldDataId,newDataId,itxinfeiFormTables);//递归拷贝
                    }
                }
            }
        }
    }

    /**
     * 递归查找子表
     * @param parentTable
     * @param itxinfeiFormTables
     */
    private void setTableChild(WorkflowFormTables parentTable, List<WorkflowFormTables> itxinfeiFormTables) {
        List<WorkflowFormTables> childs = new ArrayList<>();
        for (WorkflowFormTables itxinfeiFormTable : itxinfeiFormTables) {
            if(parentTable.getId().equals(itxinfeiFormTable.getParentId())){
                List<WorkflowFormTableFields> fields = itxinfeiFormTableFieldsMapper.listByTableId(itxinfeiFormTable.getId());
                itxinfeiFormTable.setFields(fields);
                setTableChild(itxinfeiFormTable,itxinfeiFormTables);
                itxinfeiFormTable.setTablePhysicalName("");
                childs.add(itxinfeiFormTable);
            }
        }
        parentTable.setChilds(childs);
    }

    /**
     * 递归加载子表存储的数据
     * @param parentTable
     * @param parentData
     * @param tableFieldMapping
     * @param itxinfeiFormTables
     */
    private void findSubTableData(WorkflowFormTables parentTable,Map<String, Object> parentData,Map<String, Map<String, String>> tableFieldMapping,List<WorkflowFormTables> itxinfeiFormTables){
        for (WorkflowFormTables itxinfeiFormTable : itxinfeiFormTables) {
            if(parentTable.getId().equals(itxinfeiFormTable.getParentId())){
                List<Map> results = dynamicTableMapper.listTableDataByParentId(itxinfeiFormTable, (String) parentData.get("id"));
                List<Map<String, Object>> list = new ArrayList<>();
                for (Map result : results) {
                    Map<String, Object> data = mapToResult(tableFieldMapping, result, itxinfeiFormTable.getId());
                    findSubTableData(itxinfeiFormTable,data,tableFieldMapping,itxinfeiFormTables);
                    list.add(data);
                }
                parentData.put(itxinfeiFormTable.getFieldId(),list);
            }
        }
    }

    /**
     * 把物理字段的集合，转成前端可识别的id字段集合
     * @param tableFieldMapping
     * @param map
     * @param tableId
     * @return
     */
    private Map<String,Object> mapToResult( Map<String, Map<String, String>> tableFieldMapping,Map map,String tableId){
        Map<String, String> mapping = tableFieldMapping.get(tableId);
        Map<String,Object> data = new HashMap<>();
        if(mapping!=null){
            for (String physicalName : mapping.keySet()) {
                String id = mapping.get(physicalName);
                if(id!=null){
                    Object value = map.get(physicalName);
                    if(value!=null && value instanceof String){
                        String str = (String)value;
                        if(str.startsWith(WorkflowFormConstants.JSON_PRIFEX)){
                            str = str.substring(WorkflowFormConstants.JSON_PRIFEX.length());
                            if(str.startsWith("[")){
                                value = JSON.parseArray(str);
                            }else{
                                value = JSON.parse(str);
                            }
                        }
                    }
                    data.put(id,value);
                }
            }
        }
        data.put("id",map.get("id"));
        return data;
    }

    /**
     * 查找表的标识
     * @param itxinfeiFormTables
     * @param key
     * @return
     */
    private WorkflowFormTables findWorkflowFormTables(List<WorkflowFormTables> itxinfeiFormTables,String key ){
        for (WorkflowFormTables itxinfeiFormTable : itxinfeiFormTables) {
            if(key.equals(itxinfeiFormTable.getFlag())){
                return itxinfeiFormTable;
            }
        }
        return null;
    }

}
