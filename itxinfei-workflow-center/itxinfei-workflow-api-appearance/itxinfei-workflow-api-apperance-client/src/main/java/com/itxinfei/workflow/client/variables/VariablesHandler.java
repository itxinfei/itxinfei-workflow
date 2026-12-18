package com.itxinfei.workflow.client.variables;

import com.itxinfei.workflow.api.server.common.UserInfo;

import java.util.List;

/**
 * 变量处理类
 */
public interface VariablesHandler {

    /**
     * 获取变量对应的结果
     * @param userInfo
     * @return
     */
    List<String> invoke(UserInfo userInfo);
}
