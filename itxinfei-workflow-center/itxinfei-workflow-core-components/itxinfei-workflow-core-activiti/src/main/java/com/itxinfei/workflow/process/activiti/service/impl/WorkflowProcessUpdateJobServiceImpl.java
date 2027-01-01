package com.itxinfei.workflow.process.activiti.service.impl;

import com.itxinfei.workflow.process.activiti.mapper.WorkflowProcessUpdateJobMapper;
import com.itxinfei.workflow.process.activiti.mapper.UpdateProcessTenantMapper;
import com.itxinfei.workflow.process.activiti.multilnstance.SetProcessInstanceTenantIdCmd;
import com.itxinfei.workflow.process.activiti.pojo.WorkflowProcessUpdateJob;
import com.itxinfei.workflow.process.activiti.service.UpdateProcessTenantService;
import org.activiti.engine.ManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/*
 * @author itxinfei（心飞为你飞）
 * @description 延迟更新流程实例基本信息
 * @date 2023/7/12 14:13
 * @version 1.0
 *
 **/
@Service
public class WorkflowProcessUpdateJobServiceImpl {
    @Autowired
    WorkflowProcessUpdateJobMapper itxinfeiProcessUpdateJobMapper;

    @Autowired
    ManagementService managementService;

    @Autowired
    private UpdateProcessTenantService updateProcessTenantService;

    @Autowired
    UpdateProcessTenantMapper updateProcessTenantMapper;

    @Scheduled(initialDelay = 10000,fixedRate = 5000)
    public void updateJob(){
        List<WorkflowProcessUpdateJob> list = itxinfeiProcessUpdateJobMapper.listJob();
        if(list!=null){
            for (WorkflowProcessUpdateJob itxinfeiProcessUpdateJob : list) {
                // 如果任务执行时，流程数据还未持久化到数据库中，则尝试3次,第3次会强制更新
                int count = updateProcessTenantMapper.countHiProcinst(itxinfeiProcessUpdateJob.getProcessInstanceId());
                if(count>0 || itxinfeiProcessUpdateJob.getCount()>=2) {
                    managementService.executeCommand(new SetProcessInstanceTenantIdCmd(updateProcessTenantService,
                            itxinfeiProcessUpdateJob.getProcessInstanceId(), itxinfeiProcessUpdateJob.getName(), itxinfeiProcessUpdateJob.getTenantId()));
                    itxinfeiProcessUpdateJobMapper.deleteById(itxinfeiProcessUpdateJob.getId());
                }else{
                    itxinfeiProcessUpdateJob.setCount(itxinfeiProcessUpdateJob.getCount()+1);
                    long nextTime = System.currentTimeMillis()+itxinfeiProcessUpdateJob.getDelay()*(itxinfeiProcessUpdateJob.getCount()+1);
                    itxinfeiProcessUpdateJob.setExecutedTime(new Date(nextTime));
                    itxinfeiProcessUpdateJobMapper.updateById(itxinfeiProcessUpdateJob);
                }
            }
        }
    }

}
