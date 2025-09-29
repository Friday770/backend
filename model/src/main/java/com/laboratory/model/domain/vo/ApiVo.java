package com.laboratory.model.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiVo {

    /**
     * 接口ID
     */
    private Long id;

    /**
     * 接口名称
     */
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
    private String httpMethod;

    /**
     * 接口路径
     */
    private String path;

    /**
     * 权限标识
     */
    private String permission;

    /**
     * 鉴权类型：1=登录即可访问，2=需要权限访问，3=匿名（完全开放）
     */
    private String authTypeText;

    /**
     * 接口状态：1=启用，0=禁用
     */
    private String statusText;

}
