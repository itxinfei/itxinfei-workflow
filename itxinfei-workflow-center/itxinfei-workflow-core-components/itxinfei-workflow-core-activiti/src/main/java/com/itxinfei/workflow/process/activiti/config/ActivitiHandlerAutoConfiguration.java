package com.itxinfei.workflow.process.activiti.config;


import com.itxinfei.workflow.process.activiti.behavior.WorkflowDefaultActivityBehaviorFactory;
import com.itxinfei.workflow.process.activiti.mapper.*;
import com.itxinfei.workflow.process.activiti.properties.MailServerInfoProperties;
import com.itxinfei.workflow.process.activiti.properties.ScaffoldProperties;
import com.itxinfei.workflow.process.activiti.service.UserTaskService;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.activiti.api.runtime.shared.identity.UserGroupManager;
import org.activiti.api.runtime.shared.security.SecurityManager;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.mapper.MapperFactoryBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.List;

/**
 * ActivitiHandlerAutoConfiguration
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 流程自动装配类
 * @date: 2022/12/28 10:10
 */
@Configuration
@EnableScheduling
@EnableConfigurationProperties({MailServerInfoProperties.class, ScaffoldProperties.class})
@ComponentScan("com.itxinfei.workflow.process.activiti")
public class ActivitiHandlerAutoConfiguration {

    @Bean
    public UserGroupManager userGroupManager() {
        return new UserGroupManager() {
            @Override
            public List<String> getUserGroups(String s) {
                return null;
            }

            @Override
            public List<String> getUserRoles(String s) {
                return null;
            }

            @Override
            public List<String> getGroups() {
                return null;
            }

            @Override
            public List<String> getUsers() {
                return null;
            }
        };
    }

    @Bean
    public SecurityManager securityManager() {
        return new SecurityManager() {
            @Override
            public String getAuthenticatedUserId() {
                return "miukoo-user-1";
            }

            @Override
            public List<String> getAuthenticatedUserGroups() throws SecurityException {
                return null;
            }

            @Override
            public List<String> getAuthenticatedUserRoles() throws SecurityException {
                return null;
            }
        };
    }

    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor(){
        MybatisPlusInterceptor mybatisPlusInterceptor = new MybatisPlusInterceptor();
        mybatisPlusInterceptor.addInnerInterceptor(new PaginationInnerInterceptor());
        return mybatisPlusInterceptor;
    }

    @Bean
    @ConditionalOnMissingBean
    public WorkflowDefaultActivityBehaviorFactory itxinfeiDefaultActivityBehaviorFactory() {
        return new WorkflowDefaultActivityBehaviorFactory();
    }

    @Bean("itxinfeiUserTaskService")
    @ConditionalOnMissingBean
    public UserTaskService itxinfeiUserTaskService() {
        return new UserTaskService();
    }

    @Bean
    public MapperFactoryBean<HiActinstMapper> hiActinstMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<HiActinstMapper> factoryBean = new MapperFactoryBean<>(HiActinstMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }
    @Bean
    public MapperFactoryBean<HiCommentMapper> hiCommentMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<HiCommentMapper> factoryBean = new MapperFactoryBean<>(HiCommentMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }

    @Bean
    public MapperFactoryBean<WorkflowAutoApprovalConfigMapper> hiAutoApprovalConfigMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<WorkflowAutoApprovalConfigMapper> factoryBean = new MapperFactoryBean<>(WorkflowAutoApprovalConfigMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }

    @Bean
    public MapperFactoryBean<GeBytearrayMapper> geBytearrayMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<GeBytearrayMapper> factoryBean = new MapperFactoryBean<>(GeBytearrayMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }
    @Bean
    public MapperFactoryBean<WorkflowProcessPreLaunchMapper> itxinfeiProcessPreLaunchMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<WorkflowProcessPreLaunchMapper> factoryBean = new MapperFactoryBean<>(WorkflowProcessPreLaunchMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }
    @Bean
    public MapperFactoryBean<ActRuEventSubscrMapper> actRuEventSubscrMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<ActRuEventSubscrMapper> factoryBean = new MapperFactoryBean<>(ActRuEventSubscrMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }
    @Bean
    public MapperFactoryBean<WorkflowProcessFormMapper> itxinfeiProcessFormMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<WorkflowProcessFormMapper> factoryBean = new MapperFactoryBean<>(WorkflowProcessFormMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }
    @Bean
    public MapperFactoryBean<WorkflowUserAppMapper> itxinfeiUserAppMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<WorkflowUserAppMapper> factoryBean = new MapperFactoryBean<>(WorkflowUserAppMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }
    @Bean
    public MapperFactoryBean<WorkflowSystemUserMapper> itxinfeiSystemUserMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<WorkflowSystemUserMapper> factoryBean = new MapperFactoryBean<>(WorkflowSystemUserMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }
    @Bean
    public MapperFactoryBean<WorkflowProcessCategoryMapper> itxinfeiProcessCategoryMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<WorkflowProcessCategoryMapper> factoryBean = new MapperFactoryBean<>(WorkflowProcessCategoryMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }
    @Bean
    public MapperFactoryBean<ActReModelMapper> actReModelMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<ActReModelMapper> factoryBean = new MapperFactoryBean<>(ActReModelMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }
    @Bean
    public MapperFactoryBean<ProcessApplyMapper> processApplyMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<ProcessApplyMapper> factoryBean = new MapperFactoryBean<>(ProcessApplyMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }
    @Bean
    public MapperFactoryBean<ProcessHandleMapper> processHandleMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<ProcessHandleMapper> factoryBean = new MapperFactoryBean<>(ProcessHandleMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }
    @Bean
    public MapperFactoryBean<UpdateProcessTenantMapper> updateProcessTenantMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<UpdateProcessTenantMapper> factoryBean = new MapperFactoryBean<>(UpdateProcessTenantMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }

    @Bean
    public MapperFactoryBean<ProcessInstanceMapper> processInstanceMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<ProcessInstanceMapper> factoryBean = new MapperFactoryBean<>(ProcessInstanceMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }

    @Bean
    public MapperFactoryBean<WorkflowProcessUpdateJobMapper> itxinfeiProcessUpdateJobMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<WorkflowProcessUpdateJobMapper> factoryBean = new MapperFactoryBean<>(WorkflowProcessUpdateJobMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }
}
