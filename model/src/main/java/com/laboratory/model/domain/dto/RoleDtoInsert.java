package com.laboratory.model.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 角色插入
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoleDtoInsert {

    /**
     * 角色编码
     */
    private String roleCode;

    /**
     * 角色名称
     */
    private String roleName;

}
