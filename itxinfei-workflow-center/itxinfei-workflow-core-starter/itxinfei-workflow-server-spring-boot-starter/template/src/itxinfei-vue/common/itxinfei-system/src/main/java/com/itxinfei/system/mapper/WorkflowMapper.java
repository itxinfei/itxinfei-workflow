package com.itxinfei.system.mapper;

import com.itxinfei.common.core.domain.entity.SysUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/*
 * @author itxinfei（心飞为你飞）
 * @description //TODO
 * @date 2023/7/13 17:34
 * @version 1.0
 **/
public interface WorkflowMapper {
    List<SysUser> findUserListByIdsOrQuery(@Param("ids") List<String> ids, @Param("query") String query);

    List<SysUser> findUserListByDeptId(@Param("deptId") String deptId);
}
