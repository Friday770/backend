package com.laboratory.application.security.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户修改头像
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDtoUpdateAvatar {

    @NotBlank(message = "头像不能为空")
    private String avatarUrl;

    @NotNull(message = "版本号不能为空")
    private Integer version;

}
