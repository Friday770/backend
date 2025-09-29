package com.laboratory.common.exception;

import lombok.Getter;

/**
 * 系统异常（用于处理不可预期的系统错误）（模糊）
 */
@Getter
public class SystemException extends BaseException {

    public SystemException(Integer code, String message) {
        super(code, message);
    }

    public SystemException(Integer code, String message, Throwable cause) {
        super(code, message, cause);
    }

}
