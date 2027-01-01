package com.itxinfei.workflow.form.mapper;

import com.itxinfei.workflow.form.pojo.WorkflowFormTables;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* <p>
* itxinfei_form_tables Mapper 接口
* </p>
*
* @author itxinfei（心飞为你飞）
* @since 2023-06-26 14:25:21
*/
public interface WorkflowFormTablesMapper extends BaseMapper<WorkflowFormTables> {

    @Select("select * from itxinfei_form_tables where model_id=#{modelId}")
    public List<WorkflowFormTables> listByModelId(@Param("modelId") String modelId);

    @Select("select * from itxinfei_form_tables where parent_id=#{parentId} and  field_id=#{fieldId} limit 1")
    public WorkflowFormTables selectSubTableByParentIdAndFieldId(@Param("parentId") String parentId,@Param("fieldId") String fieldId);

    @Delete("delete from itxinfei_form_tables where model_id=#{modelId}")
    public void deleteByModelId(@Param("modelId") String modelId);

}
