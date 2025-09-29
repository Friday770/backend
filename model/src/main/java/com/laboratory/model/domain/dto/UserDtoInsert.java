package com.laboratory.model.domain.dto;

import com.alibaba.fastjson2.annotation.JSONField;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 用户插入
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDtoInsert {

    /**
     * 用户名
     */
    @NotBlank(message = "用户名不能为空")
    @Size(min = 3, max = 24, message = "用户名长度在3-24个字符之间")
    private String username;

    /**
     * 用户密码
     */
    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 24, message = "密码长度在6-24个字符之间")
    private String password;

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
     * 头像
     */
    private String avatar;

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
    @NotNull(message = "身份不能为空")
    private Integer identity;

    /**
     * 地址
     */
    private String address;

    /**
     * 备注
     */
    private String remark;

}
