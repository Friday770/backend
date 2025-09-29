package com.laboratory.application.security.domain.base;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 登录用户
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginUser {

    /**
     * 用户名
     */
    @NotBlank
    @Size(min = 3, max = 24, message = "用户名长度在3-24个字符之间")
    private String username;

    /**
     * 用户密码
     */
    @NotBlank
    @Size(min = 6, max = 24, message = "密码长度在6-24个字符之间")
    private String password;

}
