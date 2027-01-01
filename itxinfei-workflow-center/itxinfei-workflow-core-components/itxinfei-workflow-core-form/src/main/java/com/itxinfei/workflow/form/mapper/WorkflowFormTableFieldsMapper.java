package com.itxinfei.workflow.form.mapper;

import com.itxinfei.workflow.api.client.form.FormDefinitionInfo;
import com.itxinfei.workflow.form.pojo.WorkflowFormTableFields;
import com.itxinfei.workflow.form.pojo.WorkflowFormTables;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* <p>
* itxinfei_form_table_fields Mapper 接口
* </p>
*
* @author itxinfei（心飞为你飞）
* @since 2023-06-26 14:25:21
*/
public interface WorkflowFormTableFieldsMapper extends BaseMapper<WorkflowFormTableFields> {

    @Select("select * from itxinfei_form_table_fields where table_id=#{tableId}")
    public List<WorkflowFormTableFields> listByTableId(@Param("tableId") String tableId);

    @Select("select control_id as fieldName, field_name as fieldLabel  from itxinfei_form_table_fields where model_id=#{modelId} and level=0")
    public List<FormDefinitionInfo> listByModelIdForProcessConfig(@Param("modelId") String modelId);

    @Select("select * from itxinfei_form_table_fields where model_id=#{modelId}")
    public List<WorkflowFormTableFields> listByModelId(@Param("modelId") String modelId);

    @Select("select * from itxinfei_form_table_fields where model_id=#{modelId} and control_id=#{controlId}")
    public WorkflowFormTableFields getByModelIdAndFieldId(@Param("modelId") String modelId, @Param("controlId") String controlId);

    @Delete("delete from itxinfei_form_table_fields where model_id=#{modelId}")
    public void deleteByModelId(@Param("modelId") String modelId);

}
