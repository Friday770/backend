package com.laboratory.common.exception;

/**
 * 异常编码
 */
public final class ExceptionCode {

    private ExceptionCode() {
    }

    /**
     * 参数/请求相关 (400xx)
     */
    public static final Integer METHOD_ARGUMENT_NOT_VALID = 40010; // JSON 参数校验失败

    public static final Integer BIND_ERROR = 40011; // 表单参数校验失败

    public static final Integer CONSTRAINT_VIOLATION = 40012; // 方法参数校验失败

    public static final Integer HTTP_MESSAGE_NOT_READABLE = 40013; // 请求体不可读或格式错误

    public static final Integer MISSING_SERVLET_REQUEST_PARAMETER = 40014; // 缺少必填参数

    public static final Integer METHOD_ARGUMENT_TYPE_MISMATCH = 40015; // 参数类型不匹配

    public static final Integer PARAM_TYPE_MISMATCH = 40016; // 参数转换失败

    /**
     * 认证/权限相关 (401/403)
     */
    public static final Integer UNAUTHENTICATED = 40100; // 未认证

    public static final Integer UNAUTHORIZED = 40300; // 未授权

    /**
     * 协议/方法/媒体类型 (405/415)
     */
    public static final Integer METHOD_NOT_ALLOWED = 40500; // HTTP 方法不支持

    public static final Integer UNSUPPORTED_MEDIA_TYPE = 41500; // 不支持的媒体类型

    /**
     * 资源/数据相关 (404/409/413)
     */
    public static final Integer NOT_FOUND_RESOURCE = 40400; // 资源不存在

    public static final Integer RESOURCE_CONFLICT = 40900; // 资源冲突（唯一键/主键重复）

    public static final Integer DATA_INTEGRITY_VIOLATION = 409001; // 数据完整性约束冲突（外键/非空等）

    public static final Integer FILE_TOO_LARGE = 41300; // 上传文件过大

    /**
     * 业务/系统错误 (500xx)
     */
    public static final Integer BUSINESS_ERROR = 50001; // 业务异常

    public static final Integer SYSTEM_ERROR = 50002; // 系统异常

    public static final Integer INTERNAL_ERROR = 50000; // 系统内部错误

}
