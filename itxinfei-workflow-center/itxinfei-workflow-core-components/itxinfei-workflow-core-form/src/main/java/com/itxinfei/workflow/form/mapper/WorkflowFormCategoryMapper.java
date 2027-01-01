package com.itxinfei.workflow.form.mapper;

import com.itxinfei.workflow.form.pojo.WorkflowFormCategory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
* <p>
* itxinfei_form_category Mapper 接口
* </p>
*
* @author itxinfei（心飞为你飞）
* @since 2023-07-04 10:20:27
*/
public interface WorkflowFormCategoryMapper extends BaseMapper<WorkflowFormCategory> {

    @Select("<script>select count(*) from itxinfei_form_category where name=#{name} and user_app_id=#{userAppId} <if test='dataId!=null'> and id<![CDATA[<>]]>#{dataId} </if></script>")
    int checkName(@Param("dataId") Long dataId, @Param("name") String name,@Param("userAppId") String userAppId);

}
