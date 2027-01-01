package com.itxinfei.workflow.form.mapper;

import com.itxinfei.workflow.form.pojo.WorkflowFormBytearray;
import com.itxinfei.workflow.form.pojo.WorkflowFormTableFields;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* <p>
* itxinfei_form_bytearray Mapper 接口
* </p>
*
* @author itxinfei（心飞为你飞）
* @since 2023-06-26 14:25:21
*/
public interface WorkflowFormBytearrayMapper extends BaseMapper<WorkflowFormBytearray> {

    @Select("select * from itxinfei_form_bytearray where data_id=#{modelId} and name=#{name}")
    public WorkflowFormBytearray getModelJson(@Param("modelId") String modelId, @Param("name") String name);

    @Delete("delete from itxinfei_form_bytearray where data_id=#{dataId}")
    void deleteByDataId(@Param("dataId") String dataId);
}
