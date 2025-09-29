package com.laboratory.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 身份枚举
 */
@Getter
@AllArgsConstructor
public enum IdentityEnum {

    ADMIN(1, "管理员"),
    USER(2, "普通用户");

    private final int code;
    private final String text;

    public static String textOf(Integer code) {
        if (code == null)
            return null;
        for (var e : values())
            if (e.code == code)
                return e.text;
        throw new IllegalArgumentException("Invalid identity code: " + code);
    }

}