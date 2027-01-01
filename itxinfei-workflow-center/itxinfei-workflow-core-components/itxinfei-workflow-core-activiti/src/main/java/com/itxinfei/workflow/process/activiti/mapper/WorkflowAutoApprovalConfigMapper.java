package com.itxinfei.workflow.process.activiti.mapper;

import com.itxinfei.workflow.process.activiti.pojo.WorkflowAutoApprovalConfig;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.activiti.engine.impl.persistence.entity.ExecutionEntity;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;

import java.util.List;

/**
* <p>
* itxinfei_auto_approval_config Mapper 接口
* </p>
*
* @author itxinfei（心飞为你飞）
* @since 2023-06-06 21:16:37
*/
@Mapper
@Component("WorkflowAutoApprovalConfigMapper")
public interface WorkflowAutoApprovalConfigMapper extends BaseMapper<WorkflowAutoApprovalConfig> {

    @Insert("insert into itxinfei_auto_approval_config(`id`,`activity_id`,`created_time`,`operate`,`process_instance_id`,`task_id`,`tenant_id`) values " +
            "(#{config.id},#{config.activityId},#{config.createdTime},#{config.operate},#{config.processInstanceId},#{config.taskId},#{config.tenantId})")
    void insertWorkflowAutoApprovalConfig(@Param("config") WorkflowAutoApprovalConfig itxinfeiAutoApprovalConfig);


    @Select("select * from itxinfei_auto_approval_config where process_instance_id = #{processInstanceId} and tenant_id = #{tenantId} and activity_id = #{key}")
    WorkflowAutoApprovalConfig selectByInstanceIdAndKey(@Param("processInstanceId")String processInstance,@Param("tenantId") String tenantId,@Param("key") String taskDefinitionKey);
}
