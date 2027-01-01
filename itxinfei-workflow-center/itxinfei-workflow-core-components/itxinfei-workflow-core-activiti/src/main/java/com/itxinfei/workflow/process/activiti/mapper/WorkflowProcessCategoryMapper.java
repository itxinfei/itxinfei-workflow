package com.itxinfei.workflow.process.activiti.mapper;

import com.itxinfei.workflow.process.activiti.pojo.WorkflowProcessCategory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
* <p>
* itxinfei_process_category Mapper 接口
* </p>
*
* @author itxinfei（心飞为你飞）
* @since 2023-06-25 08:49:27
*/
public interface WorkflowProcessCategoryMapper extends BaseMapper<WorkflowProcessCategory> {

    @Select("<script>select count(*) from itxinfei_process_category where name=#{name} and user_app_id=#{userAppId} <if test='dataId!=null'> and id<![CDATA[<>]]>#{dataId} </if></script>")
    int checkName(@Param("dataId") Long dataId, @Param("name") String name,@Param("userAppId") String userAppId);
}
