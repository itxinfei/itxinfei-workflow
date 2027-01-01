package com.itxinfei.workflow.process.activiti.handler.sys.scaffold;

import cn.hutool.core.util.StrUtil;
import com.itxinfei.workflow.cmd.handler.CmdHandler;
import com.itxinfei.workflow.common.dtos.PageResponseResult;
import com.itxinfei.workflow.common.enums.ModelTypeEnum;
import com.itxinfei.workflow.handler.HandlerIdClientEnum;
import com.itxinfei.workflow.message.Message;
import com.itxinfei.workflow.message.MessageContext;
import com.itxinfei.workflow.message.sys.pojo.ProcessModel;
import com.itxinfei.workflow.process.activiti.dto.scaffold.ScaffoldDto;
import com.itxinfei.workflow.process.activiti.dto.scaffold.ScaffoldMessage;
import com.itxinfei.workflow.process.activiti.mapper.ActReModelMapper;
import com.itxinfei.workflow.process.activiti.mapper.WorkflowUserAppMapper;
import com.itxinfei.workflow.process.activiti.pojo.ActReModel;
import com.itxinfei.workflow.process.activiti.properties.ScaffoldInfo;
import com.itxinfei.workflow.process.activiti.properties.ScaffoldProperties;
import com.itxinfei.workflow.process.activiti.util.ScaffoldExportUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.List;
import java.util.Map;


/**
 *
 * @author itxinfei（心飞为你飞）
 * @describe: 脚手架导出功能
 * @date: 2022/12/28 10:10
 */
@Component
@Slf4j
public class SYS_ScaffoldExportHandler implements CmdHandler<ScaffoldMessage> {

    @Autowired
    private ScaffoldProperties scaffoldProperties;

    @Override
    public void invoke(Message params, MessageContext messageContext) {
        ScaffoldDto scaffoldDto = (ScaffoldDto) params.getPalyload();
        Map<String, ScaffoldInfo> systems = scaffoldProperties.getSystems();
        if(systems!=null){
            ScaffoldInfo scaffoldInfo = systems.get(scaffoldDto.getTemplateName());
            log.info("===============================");
            log.info("1:{}",systems);
            log.info("2:{}",scaffoldInfo);
            if(scaffoldInfo!=null) {
                File file = ScaffoldExportUtil.exportScaffold(scaffoldDto, new File(scaffoldInfo.getTemplatePath()), new File(scaffoldInfo.getTempPath()));
                messageContext.addResultAndCount("download",file);
                messageContext.addResultAndCount("downloadName",scaffoldDto.getVersion()+".zip");
            }else{
                messageContext.addError("msg","没有找到服务端配置，不能导出");
            }
        }else{
            messageContext.addError("msg","没有找到服务端配置，不能导出");
        }
    }

    @Override
    public String getId() {
        return HandlerIdClientEnum.SYS_SCAFFOLD_EXPORT.getId();
    }
}
