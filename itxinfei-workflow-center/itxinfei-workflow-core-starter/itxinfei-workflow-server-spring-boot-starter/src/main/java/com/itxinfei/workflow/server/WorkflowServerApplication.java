package com.itxinfei.workflow.server;

import org.activiti.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WorkflowServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(WorkflowServerApplication.class,args);
    }

    @Autowired
    ProcessEngineConfigurationImpl processEngineConfiguration;
}
