package com.laboratory.business.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.laboratory.business.service.ILoginLogService;
import com.laboratory.infrastructure.mybatis.domain.entity.LoginLog;
import com.laboratory.infrastructure.mybatis.mapper.LoginLogMapper;

public class LoginLogServiceImpl extends ServiceImpl<LoginLogMapper, LoginLog> implements ILoginLogService {
}
