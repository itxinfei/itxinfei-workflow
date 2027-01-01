package com.itxinfei.workflow.process.activiti.mapper;

import com.itxinfei.workflow.process.activiti.pojo.WorkflowProcessUpdateJob;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
* <p>
* itxinfei_process_update_job Mapper 接口
* </p>
*
* @author itxinfei（心飞为你飞）
* @since 2023-07-12 14:01:50
*/
public interface WorkflowProcessUpdateJobMapper extends BaseMapper<WorkflowProcessUpdateJob> {


    @Select("select * from itxinfei_process_update_job where executed_time <= now() limit 10")
    List<WorkflowProcessUpdateJob> listJob();
}
