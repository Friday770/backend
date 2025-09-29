package com.laboratory.application.security.service.impl;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.laboratory.application.security.service.AuthorityService;
import com.laboratory.infrastructure.mybatis.mapper.ApiMapper;
import com.laboratory.infrastructure.mybatis.mapper.MenuMapper;
import com.laboratory.infrastructure.mybatis.mapper.RoleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthorityServiceImpl implements AuthorityService {

    private final RoleMapper roleMapper;

    private final MenuMapper menuMapper;

    private final ApiMapper apiMapper;

    @Override
    public Set<String> getAuthorities(Long userId) {
        Set<String> authorities = new LinkedHashSet<>();
        /**
         * 角色权限
         */
        List<String> roleCodesByUserId = roleMapper.selectRoleCodesByUserId(userId);
        roleCodesByUserId.stream()
                .filter(StringUtils::isNotBlank)
                .map(roleCode -> "ROLE_" + roleCode)
                .forEach(authorities::add);
        /**
         * 菜单权限
         */
        List<String> menuPermissionsByUserId = menuMapper.selectMenuPermissionsByUserId(userId);
        menuPermissionsByUserId.stream()
                .filter(StringUtils::isNotBlank)
                .forEach(authorities::add);
        /**
         * 接口权限
         */
        List<String> apiPermissionsByUserId = apiMapper.selectApiPermissionsByUserId(userId);
        apiPermissionsByUserId.stream()
                .filter(StringUtils::isNotBlank)
                .forEach(authorities::add);
        return authorities;
    }

}
