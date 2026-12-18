package com.itxinfei.easy.mapper;

import com.github.pagehelper.Page;
import com.itxinfei.easy.entity.User;
import com.itxinfei.easy.vo.UserVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface WorkflowMapper {

    List<User> findUserListByIdsOrQuery(@Param("ids") List<String> ids,@Param("query") String query);

}
