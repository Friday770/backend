package com.laboratory.application.security.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 重置密码
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDtoResetPassword {

    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 24, message = "密码长度在6-24个字符之间")
    private String newPassword;

    @NotNull(message = "版本不能为空")
    private Integer version;

}
