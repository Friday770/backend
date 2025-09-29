package com.laboratory.infrastructure.mybatis.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;
import com.laboratory.infrastructure.mybatis.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 用户实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName(value = "sys_user")
public class User extends BaseEntity {

    /**
     * 用户名（账号）
     */
    private String username;

    /**
     * 用户密码（密码）
     */
    private String password;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 生日
     */
    private LocalDate birthday;

    /**
     * 性别：0=女，1=男
     */
    private Integer gender;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 身份：1=管理员，2=普通用户
     */
    // TODO 根据用户身份直接向sys_user_role表插入数据
    private Integer identity;

    /**
     * 地址
     */
    private String address;

    /**
     * 帐号状态：1=启用，0=禁用
     */
    private Integer status;

    /**
     * 上次登录IP
     */
    private String lastLoginIp;

    /**
     * 上次登录时间
     */
    private LocalDateTime lastLoginTime;

    /**
     * 密码更新时间
     */
    private LocalDateTime passwordUpdateTime;

    /**
     * 乐观锁
     */
    @Version
    private Integer version;

    /**
     * 备注
     */
    private String remark;

}
