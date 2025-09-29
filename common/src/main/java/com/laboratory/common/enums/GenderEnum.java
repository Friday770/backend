package com.laboratory.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 性别枚举
 */
@Getter
@AllArgsConstructor
public enum GenderEnum {

    FEMALE(0, "女"),
    MALE(1, "男");

    private final int code;
    private final String text;

    public static String textOf(Integer code) {
        if (code == null)
            return null;
        for (var e : values())
            if (e.code == code)
                return e.text;
        throw new IllegalArgumentException("Invalid gender code: " + code);
    }

}