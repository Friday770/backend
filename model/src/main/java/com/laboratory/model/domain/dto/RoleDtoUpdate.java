package com.laboratory.model.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 角色修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoleDtoUpdate {

    /**
     * 角色编码
     */
    private String roleCode;

    /**
     * 角色名称
     */
    private String roleName;

    /**
     * 角色状态：1=启用，0=禁用
     */
    private Integer status;

}
