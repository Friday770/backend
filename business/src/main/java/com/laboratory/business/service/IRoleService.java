package com.laboratory.business.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.laboratory.infrastructure.mybatis.domain.entity.Role;
import com.laboratory.model.domain.dto.RoleDtoInsert;

public interface IRoleService extends IService<Role> {

    boolean addRole(RoleDtoInsert roleDtoInsert);

}
