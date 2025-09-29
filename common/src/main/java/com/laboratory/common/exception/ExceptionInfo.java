package com.laboratory.common.exception;

/**
 * 异常信息
 */
public final class ExceptionInfo {

    private ExceptionInfo() {
    }

    /**
     * 参数/请求相关
     */
    public static final String methodArgumentNotValidException = "JSON 参数校验失败";

    public static final String bindException = "表单参数校验失败";

    public static final String constraintViolationException = "方法参数校验失败";

    public static final String httpMessageNotReadable = "请求体不可读或格式错误";

    public static final String missingServletRequestParameter = "缺少必填参数";

    public static final String methodArgumentTypeMismatch = "参数类型不匹配";

    public static final String paramTypeMismatch = "参数转换失败";

    /**
     * 认证/权限相关
     */
    public static final String authenticationException = "认证异常处理";

    public static final String accessDeniedException = "权限异常处理";

    /**
     * 协议/方法/媒体类型
     */
    public static final String httpMethodNotSupported = "HTTP 方法不被允许";

    public static final String mediaTypeNotSupported = "不支持的媒体类型";

    /**
     * 资源/数据相关
     */
    public static final String notFoundResource = "资源不存在";

    public static final String resourceConflict = "资源冲突（唯一键约束）";

    public static final String dataIntegrityViolation = "数据完整性约束冲突";

    public static final String fileTooLarge = "上传文件过大";

    /**
     * 业务/系统错误
     */
    public static final String businessException = "业务处理异常";

    public static final String systemException = "系统运行异常";

    public static final String internalServerError = "服务器内部错误，请联系管理员";

}
