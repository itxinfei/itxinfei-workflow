package com.itxinfei.workflow.form.config;

import com.itxinfei.workflow.form.mapper.*;
import com.itxinfei.workflow.form.sql.manage.WorkflowArgValidateManage;
import com.itxinfei.workflow.form.sql.manage.WorkflowSqlExchangeManage;
import com.itxinfei.workflow.form.validate.ValidateManager;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.mapper.MapperFactoryBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * WorkflowFormAutoConfiguration
 *
 * @author itxinfei（心飞为你飞）
 * @describe: itxinfei表单自动配置类
 * @date: 2022/12/28 10:10
 */
@Configuration
@ComponentScan({"com.itxinfei.workflow.form"})
public class WorkflowFormAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public WorkflowSqlExchangeManage sqlExchangeManageInit() {
        WorkflowSqlExchangeManage itxinfeiSqlExchangeManage = new WorkflowSqlExchangeManage();
        return itxinfeiSqlExchangeManage;
    }

    @Bean
    @ConditionalOnMissingBean
    public WorkflowArgValidateManage argValidateManageInit() {
        WorkflowArgValidateManage itxinfeiArgValidateManage = new WorkflowArgValidateManage();
        return itxinfeiArgValidateManage;
    }

    @Bean
    @ConditionalOnMissingBean
    public ValidateManager validateManagerInit() {
        ValidateManager validateManager = new ValidateManager();
        return validateManager;
    }

    @Bean
    public MapperFactoryBean<WorkflowFormBytearrayMapper> itxinfeiFormBytearrayMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<WorkflowFormBytearrayMapper> factoryBean = new MapperFactoryBean<>(WorkflowFormBytearrayMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }

    @Bean
    public MapperFactoryBean<WorkflowFormModelMapper> itxinfeiFormModelMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<WorkflowFormModelMapper> factoryBean = new MapperFactoryBean<>(WorkflowFormModelMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }

    @Bean
    public MapperFactoryBean<WorkflowFormTableFieldsMapper> itxinfeiFormTableFieldsMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<WorkflowFormTableFieldsMapper> factoryBean = new MapperFactoryBean<>(WorkflowFormTableFieldsMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }

    @Bean
    public MapperFactoryBean<WorkflowFormTablesMapper> itxinfeiFormTablesMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<WorkflowFormTablesMapper> factoryBean = new MapperFactoryBean<>(WorkflowFormTablesMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }

    @Bean
    public MapperFactoryBean<DynamicTableMapper> dynamicTableMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<DynamicTableMapper> factoryBean = new MapperFactoryBean<>(DynamicTableMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }

    @Bean
    public MapperFactoryBean<WorkflowFormCategoryMapper> itxinfeiFormCategoryMapper(SqlSessionFactory sqlSessionFactory) {
        MapperFactoryBean<WorkflowFormCategoryMapper> factoryBean = new MapperFactoryBean<>(WorkflowFormCategoryMapper.class);
        factoryBean.setSqlSessionFactory(sqlSessionFactory);
        return factoryBean;
    }
}
