package com.itxinfei.workflow.form.sql.impl;

import com.itxinfei.workflow.form.annocation.FieldName;
import com.itxinfei.workflow.form.annocation.TableName;
import com.itxinfei.workflow.form.pojo.BasePojo;
import com.itxinfei.workflow.form.sql.enums.FunctionEnum;
import com.itxinfei.workflow.form.sql.manage.WorkflowSqlExchangeHandler;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * QuerySqlHandler
 *
 * @author itxinfei（心飞为你飞）
 * @describe: sql查询sql转换器
 * @date: 2022/12/28 10:10
 */
@Component
public class QuerySqlHandler implements WorkflowSqlExchangeHandler {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(QuerySqlHandler.class);

    @Override
    public String exchangeSql(BasePojo... objects) {
        StringBuilder stringBuilder = new StringBuilder();
        if (objects != null && objects.length > 0) {
            BasePojo object = objects[0];
            Class<?> clazz = object.getClass();

            stringBuilder.append("SELECT * FROM ");
            stringBuilder.append(getTableName(clazz));

            List<String> conditions = new ArrayList<>();

            Field[] fields = clazz.getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                try {
                    Object value = field.get(object);
                    if (value != null) {
                        if (field.isAnnotationPresent(FieldName.class)) {
                            // 字段有自定义注解
                            FieldName fieldNameAnnotation = field.getAnnotation(FieldName.class);
                            String columnName = fieldNameAnnotation.value();
                            conditions.add(columnName + " = " + formatValue(value));
                        } else {
                            // 字段没有自定义注解，直接使用字段名
                            conditions.add(field.getName() + " = " + formatValue(value));
                        }
                    }
                } catch (IllegalAccessException e) {
                    log.error("反射读取字段值失败", e);
                }
            }

            if (!conditions.isEmpty()) {
                stringBuilder.append(" WHERE ");
                stringBuilder.append(String.join(" AND ", conditions));
            }

            return stringBuilder.toString();
        } else {
            return null;
        }
    }

    private String getTableName(Class<?> clazz) {
        if (clazz.isAnnotationPresent(TableName.class)) {
            // 获取类上的自定义注解
            TableName tableNameAnnotation = clazz.getAnnotation(TableName.class);
            return tableNameAnnotation.value();
        } else {
            // 如果没有自定义注解，可以根据业务逻辑处理此情况
            return null;
        }
    }

    private String formatValue(Object value) {
        if (value == null) {
            return "NULL";
        } else if (value instanceof String) {
            return "'" + value + "'";
        } else {
            return value.toString();
        }
    }

    @Override
    public FunctionEnum getFunctionEnum() {
        return FunctionEnum.SELECT;
    }
}
