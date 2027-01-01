package com.itxinfei.workflow.process.activiti.mapper;

import com.itxinfei.workflow.process.activiti.pojo.WorkflowSystemUser;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowUserApp;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
* <p>
* itxinfei_user_app Mapper 接口
* </p>
*
* @author itxinfei（心飞为你飞）
* @since 2023-06-21 20:33:40
*/
public interface WorkflowSystemUserMapper extends BaseMapper<WorkflowSystemUser> {

    @Select("<script>select count(*) from itxinfei_system_user where username=#{username} <if test='dataId!=null'> and id<![CDATA[<>]]>#{dataId} </if></script>")
    public int checkUsername(@Param("dataId") String dataId,@Param("username")String username);


    @Select("select * from itxinfei_system_user where username=#{username}")
    WorkflowSystemUser selectByUsername(@Param("username")String username);

    @Select("select u.* " +
            "from itxinfei_user_app a " +
            "    left join itxinfei_system_user u on a.user_id = u.id " +
            "where u.id = #{id} " +
            "    or (a.app_id = #{tenantId} " +
            "        and u.external_admin_id = #{id} ) limit 1")
    WorkflowSystemUser selectByIdAndTenantId(@Param("id")String id,@Param("tenantId")String tenantId);
}
