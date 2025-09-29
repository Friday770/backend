package com.laboratory.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 鉴权类型枚举
 */
@Getter
@AllArgsConstructor
public enum AuthTypeEnum {

    LOGIN(1, "登录即可访问"),
    AUTHENTICATED(2, "需要权限访问"),
    ANONYMOUS(3, "匿名（完全开放）");

    private final int code;
    private final String text;

    public static String textOf(Integer code) {
        if (code == null)
            return null;
        for (var e : values())
            if (e.code == code)
                return e.text;
        throw new IllegalArgumentException("Invalid authType code: " + code);
    }

}
