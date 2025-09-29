package com.laboratory.business.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.laboratory.infrastructure.mybatis.domain.entity.OperateLog;

public interface IOperateLogService extends IService<OperateLog> {

    void addOperateLog(OperateLog operateLog);

}
