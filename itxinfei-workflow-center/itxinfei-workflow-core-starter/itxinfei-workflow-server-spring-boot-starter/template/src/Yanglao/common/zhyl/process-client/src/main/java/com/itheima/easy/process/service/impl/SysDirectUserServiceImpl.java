package com.itxinfei.easy.process.service.impl;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.api.client.dto.VariablesGetDTO;
import com.itxinfei.workflow.api.client.dto.VariablesQueryDTO;
import com.itxinfei.workflow.api.client.dto.VariablesResultDTO;
import com.itxinfei.workflow.api.client.dto.VariablesTreeDTO;
import com.itxinfei.workflow.client.service.variables.SysDirectUserService;
import com.itxinfei.easy.constant.SuperConstant;
import com.itxinfei.easy.entity.Dept;
import com.itxinfei.easy.entity.User;
import com.itxinfei.easy.mapper.DeptMapper;
import com.itxinfei.easy.mapper.WorkflowMapper;
import com.itxinfei.easy.mapper.UserMapper;
import com.itxinfei.easy.service.DeptService;
import com.itxinfei.easy.utils.NoProcessing;
import com.itxinfei.easy.vo.DeptVo;
import com.itxinfei.easy.vo.UserVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/*
 * @author itxinfei（心飞为你飞）
 * @description 实现获取系统用户的接口
 * @date 2023/6/29 20:44
 * @version 1.0
 **/
@Service
public class SysDirectUserServiceImpl implements SysDirectUserService {

    @Autowired
    WorkflowMapper itxinfeiMapper;

    @Autowired
    UserMapper userMapper;

    @Autowired
    DeptService deptService;

    @Autowired
    DeptMapper deptMapper;

    /**
     * 通过IDS获取用户：在通过id换取用户名时使用
     * @param getDTO
     * @return
     */
    @Override
    public List<VariablesResultDTO> get(VariablesGetDTO getDTO) {
        List<User> list = itxinfeiMapper.findUserListByIdsOrQuery(getDTO.getId(),null);
        return convertTo(list);
    }

    /**
     * 通过IDS、或者搜索关键字搜索用户：在配置流程时使用
     * @param queryDTO
     * @return
     */
    @Override
    public List<VariablesResultDTO> query(VariablesQueryDTO queryDTO) {
        List<User> list = itxinfeiMapper.findUserListByIdsOrQuery(null,queryDTO.getQuery());
        return convertTo(list);
    }

    /**
     * 在树形选择用户时使用，建议按以下规则实现：部门为可展开的节点，用户为可选择的节点
     * @param treeDTO
     * @return
     */
    @Override
    public List<VariablesResultDTO> tree(VariablesTreeDTO treeDTO) {
        String parentId = treeDTO.getParentId();
        if(StrUtil.isEmpty(parentId)){
            parentId = "100001000000000";
        }
        DeptVo deptVo = DeptVo.builder()
                .dataState(SuperConstant.DATA_STATE_0)
                .parentDeptNo(NoProcessing.processString(parentId))
                .build();
        // 获取部门信息
        List<Dept> deptList = deptMapper.selectList(deptVo);
        List<VariablesResultDTO> deptDTOList = new ArrayList<>();
        if(deptList!=null) {
            deptDTOList = deptList.stream().map(dept -> {
                VariablesResultDTO dto = new VariablesResultDTO();
                dto.setName(dept.getDeptName());
                dto.setId(dept.getDeptNo());
                dto.setSelect(false);
                return dto;
            }).collect(Collectors.toList());
        }
        // 获取部门人员信息
        List<VariablesResultDTO> userDTOList = new ArrayList<>();
        if(!"100001000000000".equalsIgnoreCase(parentId)) {
            UserVo userVo = new UserVo();
            userVo.setDeptNo(NoProcessing.processString(parentId));
            List<User> userList = userMapper.selectList(userVo);
            if (userList != null) {
                userDTOList = userList.stream().map(user -> {
                    VariablesResultDTO dto = new VariablesResultDTO();
                    dto.setName(user.getRealName());
                    dto.setId("" + user.getId());
                    dto.setSelect(true);
                    return dto;
                }).collect(Collectors.toList());
            }
        }
        // 合并结果
        deptDTOList.addAll(userDTOList);
        return deptDTOList;
    }

    private List<VariablesResultDTO> convertTo(List<User> list){
        if(list!=null){
            return list.stream().map( user -> {
                VariablesResultDTO dto = new VariablesResultDTO();
                dto.setName(user.getRealName());
                dto.setId(""+user.getId());
                dto.setSelect(true);
                return dto;
            }).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

}
