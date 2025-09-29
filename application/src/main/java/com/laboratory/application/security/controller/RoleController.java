package com.laboratory.application.security.controller;

import com.laboratory.business.service.IRoleService;
import com.laboratory.common.response.ResponseCode;
import com.laboratory.common.response.ResponseInfo;
import com.laboratory.common.response.ResponseResult;
import com.laboratory.infrastructure.mybatis.domain.entity.Role;
import com.laboratory.model.converter.RoleConverter;
import com.laboratory.model.domain.dto.RoleDtoInsert;
import com.laboratory.model.domain.vo.RoleVo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {

    private final IRoleService roleService;

    private final RoleConverter roleConverter;

    /**
     * 获取角色列表
     *
     * @return
     */
    @GetMapping
    @PreAuthorize("hasAuthority('sys:role:view')")
    public ResponseResult listRoles() {
        List<RoleVo> roleVoList = roleService.list().stream()
                .map(roleConverter::toRoleVo)
                .toList();
        return new ResponseResult(
                ResponseCode.GET_SUCCESS,
                ResponseInfo.GET_SUCCESS,
                roleVoList
        );
    }

    /**
     * 新增角色
     *
     * @param roleDtoInsert 角色信息
     * @return 新增结果
     */
    @PostMapping
    @PreAuthorize("hasAuthority('sys:role:add')")
    public ResponseResult addRole(@Validated @RequestBody RoleDtoInsert roleDtoInsert) {
        boolean result = roleService.addRole(roleDtoInsert);
        return new ResponseResult(
                result ? ResponseCode.SAVE_SUCCESS : ResponseCode.SAVE_ERROR,
                result ? ResponseInfo.SAVE_SUCCESS : ResponseInfo.SAVE_ERROR,
                result
        );
    }

    /**
     * 查询角色
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('sys:role:query')")
    public ResponseResult getRoleById(@PathVariable Long id) {
        Role role = roleService.getById(id);
        return new ResponseResult(
                role != null ? ResponseCode.GET_SUCCESS : ResponseCode.GET_ERROR,
                role != null ? ResponseInfo.GET_SUCCESS : ResponseInfo.GET_ERROR,
                role != null ? roleConverter.toRoleVo(role) : null
        );
    }

}
