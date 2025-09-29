package com.laboratory.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 状态枚举
 */
@Getter
@AllArgsConstructor
public enum StatusEnum {

    DISABLED(0, "禁用"),
    ENABLED(1, "启用");

    private final int code;
    private final String text;

    public static String textOf(Integer code) {
        if (code == null)
            return null;
        for (var e : values())
            if (e.code == code)
                return e.text;
        throw new IllegalArgumentException("Invalid status code: " + code);
    }

}