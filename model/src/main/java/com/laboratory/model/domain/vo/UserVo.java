package com.laboratory.model.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserVo {

    /**
     * 用户ID（删除用户，修改用户，查询用户）
     */
    private Long id;

    /**
     * 用户名
     */
    private String username;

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
    private String genderText;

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
    private String identityText;

    /**
     * 地址
     */
    private String address;

    /**
     * 帐号状态：1=启用，0=禁用
     */
    private String statusText;

    /**
     * 上次登录时间
     */
    private LocalDateTime lastLoginTime;

    /**
     * 乐观锁（修改用户）
     */
    private Integer version;

    /**
     * 备注
     */
    private String remark;

}
