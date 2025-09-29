package com.laboratory.model.domain.dto;

import com.alibaba.fastjson2.annotation.JSONField;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 用户修改
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDtoUpdate {

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 生日
     */
    @JSONField(format = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;

    /**
     * 性别：0=女，1=男
     */
    private Integer gender;

    /**
     * 邮箱
     */
    @Email
    private String email;

    /**
     * 手机号
     */
    @Pattern(
            regexp = "^1(3\\d|4[5-9]|5[0-35-9]|6[2567]|7[0-8]|8\\d|9[0-35-9])\\d{8}$",
            message = "手机号格式不正确"
    )
    private String phone;

    /**
     * 身份：1=管理员，2=普通用户
     */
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
     * 乐观锁
     */
    @NotNull(message = "版本号不能为空")
    private Integer version;

    /**
     * 备注
     */
    private String remark;

}
