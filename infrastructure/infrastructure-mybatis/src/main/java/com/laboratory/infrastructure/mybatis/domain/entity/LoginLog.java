package com.laboratory.infrastructure.mybatis.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 登录日志实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "sys_login_log")
public class LoginLog implements Serializable {

    /**
     * 序列化ID
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 链路追踪ID（关联技术日志）
     */
    private String traceId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 用户ID（登录失败时可为空）
     */
    private Long userId;

    /**
     * 登录来源IP
     */
    private String loginIp;

    /**
     * 客户端环境信息
     */
    private String userAgent;

    /**
     * 登录结果：1=成功，0=失败
     */
    private Integer result;

    /**
     * 失败原因
     */
    private String reason;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

}
