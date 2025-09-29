package com.laboratory.model.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 接口插入
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiDtoInsert {

    /**
     * 接口名称
     */
    @NotBlank(message = "接口名称不能为空")
    private String apiName;

    /**
     * 模块名
     */
    private String service;

    /**
     * 子模块名
     */
    private String module;

    /**
     * HTTP方法
     */
    @NotBlank(message = "HTTP方法不能为空")
    private String httpMethod;

    /**
     * 接口路径
     */
    @NotBlank(message = "接口路径不能为空")
    private String path;

    /**
     * 权限标识
     */
    private String permission;

    /**
     * 鉴权类型：1=登录即可访问，2=需要权限访问，3=匿名（完全开放）
     */
    @NotNull(message = "鉴权类型不能为空")
    private Integer authType;

}
