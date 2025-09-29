package com.laboratory.common.exception;

import lombok.Getter;

/**
 * 业务异常（用于处理可预期的业务错误）（准确）
 */
@Getter
public class BusinessException extends BaseException {

    public BusinessException(Integer code, String message) {
        super(code, message);
    }

    public BusinessException(Integer code, String message, Throwable cause) {
        super(code, message, cause);
    }

}
