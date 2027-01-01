package com.itxinfei.workflow.form.mapper;

import com.itxinfei.workflow.api.client.form.FormDataList;
import com.itxinfei.workflow.form.pojo.WorkflowFormTableFields;
import com.itxinfei.workflow.form.pojo.WorkflowFormTables;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/*
 * @author itxinfei（心飞为你飞）
 * @description 动态表数据查询，用于动态表单的数据查询
 * @date 2023/7/3 11:58
 * @version 1.0
 **/
public interface DynamicTableMapper {

    @Select("select * from `${table.tablePhysicalName}` where id=#{dataId}")
    public Map listTableDataById(@Param("table") WorkflowFormTables table,@Param("dataId")String dataId);

    @Select("select * from `${table.tablePhysicalName}` where parent_id=#{parentId}")
    public List<Map> listTableDataByParentId(@Param("table") WorkflowFormTables table,@Param("parentId")String parentId);

    public List<Map> listTableDataForPage(@Param("table") WorkflowFormTables table,@Param("formData") FormDataList formData);

    public long countTableDataForPage(@Param("table") WorkflowFormTables table,@Param("formData") FormDataList formData);

    @Delete("delete from `${table.tablePhysicalName}` where id=#{dataId}")
    public int deleteById(@Param("table") WorkflowFormTables table,@Param("dataId")String dataId);

    int copyRowData(@Param("table") WorkflowFormTables mainTable,@Param("fields")  List<WorkflowFormTableFields> fields,
                    @Param("oldDataId") String oldDataId, @Param("newDataId") String newDataId,@Param("parentId")  String parentId);
}
