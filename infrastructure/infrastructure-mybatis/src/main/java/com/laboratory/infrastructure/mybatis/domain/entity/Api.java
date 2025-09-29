package com.laboratory.infrastructure.mybatis.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.laboratory.infrastructure.mybatis.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * 接口实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName(value = "sys_api")
public class Api extends BaseEntity {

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
    private Integer authType;

    /**
     * 接口状态：1=启用，0=禁用
     */
    private Integer status;

}
