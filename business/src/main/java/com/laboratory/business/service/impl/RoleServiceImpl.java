package com.laboratory.business.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.laboratory.business.service.IRoleService;
import com.laboratory.common.exception.BusinessException;
import com.laboratory.infrastructure.mybatis.domain.entity.Role;
import com.laboratory.infrastructure.mybatis.mapper.RoleMapper;
import com.laboratory.model.converter.RoleConverter;
import com.laboratory.model.domain.dto.RoleDtoInsert;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@RequiredArgsConstructor
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements IRoleService {

    private final RoleConverter roleConverter;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addRole(RoleDtoInsert roleDtoInsert) {
        String roleCode = roleDtoInsert.getRoleCode() != null ? roleDtoInsert.getRoleCode().trim() : null;
        String roleName = roleDtoInsert.getRoleName() != null ? roleDtoInsert.getRoleName().trim() : null;
        if (StringUtils.hasText(roleCode) && lambdaQuery().eq(Role::getRoleCode, roleCode).count() > 0) {
            throw new BusinessException(null, "角色编码已存在");
        }
        if (StringUtils.hasText(roleName) && lambdaQuery().eq(Role::getRoleName, roleName).count() > 0) {
            throw new BusinessException(null, "角色名称已存在");
        }
        Role role = roleConverter.toRole(roleDtoInsert);
        role.setRoleCode(roleCode);
        role.setRoleName(roleName);
        return save(role);
    }

}
