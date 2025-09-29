package com.laboratory.business.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.laboratory.business.service.IOperateLogService;
import com.laboratory.infrastructure.mybatis.domain.entity.OperateLog;
import com.laboratory.infrastructure.mybatis.mapper.OperateLogMapper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.transaction.annotation.Transactional;

public class OperateLogServiceImpl extends ServiceImpl<OperateLogMapper, OperateLog> implements IOperateLogService {

    @Override
    @Async("logExecutor")
    @Transactional(rollbackFor = Exception.class)
    public void addOperateLog(OperateLog operateLog) {
        save(operateLog);
    }

}
