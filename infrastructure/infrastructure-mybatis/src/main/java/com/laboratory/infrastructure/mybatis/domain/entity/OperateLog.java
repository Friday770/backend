package com.laboratory.infrastructure.mybatis.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 操作日志实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "sys_operate_log")
public class OperateLog implements Serializable {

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
     * 用户ID
     */
    private Long userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 业务模块，如：用户管理
     */
    private String module;

    /**
     * 操作类型，如：查询、添加、修改、删除
     */
    private String action;

    /**
     * 请求方法名，如：com.laboratory.controller.UserController.add()
     */
    private String method;

    /**
     * 请求IP
     */
    private String requestIp;

    /**
     * 请求URL
     */
    private String requestUrl;

    /**
     * 请求参数
     */
    private String requestParam;

    /**
     * 请求方法
     */
    private String requestMethod;

    /**
     * 执行结果：1=成功，0=失败
     */
    private Integer result;

    /**
     * 错误信息
     */
    private String errorMsg;

    /**
     * 请求耗时，单位：毫秒
     */
    private Integer costMs;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

}
