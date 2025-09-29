package com.laboratory.application.exception;

import com.laboratory.common.exception.BusinessException;
import com.laboratory.common.exception.ExceptionCode;
import com.laboratory.common.exception.ExceptionInfo;
import com.laboratory.common.exception.SystemException;
import com.laboratory.common.response.ResponseResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.convert.ConversionFailedException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.BindException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 全局异常处理（方法级错误处理器）
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 统一异常处理
     *
     * @param httpStatus
     * @param code
     * @param message
     * @param data
     * @return
     */
    private ResponseEntity<ResponseResult> responseException(
            HttpStatus httpStatus,
            Integer code,
            String message,
            Object data,
            Throwable cause
    ) {
        if (httpStatus.is5xxServerError()) {
            log.error("[{}] code={} msg={}", httpStatus.value(), code, message, cause);
        } else {
            log.warn("[{}] code={} msg={}", httpStatus.value(), code, message);
        }
        return ResponseEntity.status(httpStatus).body(
                new ResponseResult(
                        code,
                        message,
                        data
                )
        );
    }

    /**
     * JSON 参数校验失败
     *
     * @param e
     * @return
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseResult> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        Map<String, String> errors = new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors().forEach(
                error -> errors.putIfAbsent(error.getField(), error.getDefaultMessage())
        );
        return responseException(
                HttpStatus.BAD_REQUEST,
                ExceptionCode.METHOD_ARGUMENT_NOT_VALID,
                ExceptionInfo.methodArgumentNotValidException,
                errors,
                e
        );
    }

    /**
     * 表单参数校验失败
     *
     * @param e
     * @return
     */
    @ExceptionHandler(BindException.class)
    public ResponseEntity<ResponseResult> handleBindException(BindException e) {
        Map<String, String> errors = new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors().forEach(
                error -> errors.putIfAbsent(error.getField(), error.getDefaultMessage())
        );
        return responseException(
                HttpStatus.BAD_REQUEST,
                ExceptionCode.BIND_ERROR,
                ExceptionInfo.bindException,
                errors,
                e
        );
    }

    /**
     * 方法参数校验失败
     *
     * @param e
     * @return
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ResponseResult> handleConstraintViolationException(ConstraintViolationException e) {
        Map<String, String> errors = new LinkedHashMap<>();
        e.getConstraintViolations().forEach(
                v -> {
                    String path = v.getPropertyPath() == null ? "" : v.getPropertyPath().toString();
                    String field = path.contains(".") ? path.substring(path.lastIndexOf('.') + 1) : path;
                    errors.put(field, v.getMessage());
                }
        );
        return responseException(
                HttpStatus.BAD_REQUEST,
                ExceptionCode.CONSTRAINT_VIOLATION,
                ExceptionInfo.constraintViolationException,
                errors,
                e
        );
    }

    /**
     * 请求体不可读或格式错误
     *
     * @param e
     * @return
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ResponseResult> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        return responseException(
                HttpStatus.BAD_REQUEST,
                ExceptionCode.HTTP_MESSAGE_NOT_READABLE,
                ExceptionInfo.httpMessageNotReadable,
                null,
                e
        );
    }

    /**
     * 缺少必填参数
     *
     * @param e
     * @return
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ResponseResult> handleMissingServletRequestParameterException(MissingServletRequestParameterException e) {
        Map<String, String> errors = Map.of(e.getParameterName(), "Required parameter is missing");
        return responseException(
                HttpStatus.BAD_REQUEST,
                ExceptionCode.MISSING_SERVLET_REQUEST_PARAMETER,
                ExceptionInfo.missingServletRequestParameter,
                errors,
                e
        );
    }

    /**
     * 参数类型不匹配
     *
     * @param e
     * @return
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ResponseResult> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e) {
        String expect = e.getRequiredType().getSimpleName();
        Map<String, String> errors = Map.of(e.getName(), "The type should be:" + expect);
        return responseException(
                HttpStatus.BAD_REQUEST,
                ExceptionCode.METHOD_ARGUMENT_TYPE_MISMATCH,
                ExceptionInfo.methodArgumentTypeMismatch,
                errors,
                e
        );
    }

    /**
     * 参数转换失败
     *
     * @param e
     * @return
     */
    @ExceptionHandler(ConversionFailedException.class)
    public ResponseEntity<ResponseResult> handleConversionFailedException(ConversionFailedException e) {
        return responseException(
                HttpStatus.BAD_REQUEST,
                ExceptionCode.PARAM_TYPE_MISMATCH,
                ExceptionInfo.paramTypeMismatch,
                null,
                e
        );
    }


    /**
     * 认证异常处理
     *
     * @param e
     * @return
     */
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ResponseResult> handleAuthenticationException(AuthenticationException e) {
        return responseException(
                HttpStatus.UNAUTHORIZED,
                ExceptionCode.UNAUTHENTICATED,
                ExceptionInfo.authenticationException,
                null,
                e
        );
    }

    /**
     * 权限异常处理
     *
     * @param e
     * @return
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ResponseResult> handleAccessDeniedException(AccessDeniedException e) {
        return responseException(
                HttpStatus.FORBIDDEN,
                ExceptionCode.UNAUTHORIZED,
                ExceptionInfo.accessDeniedException,
                null,
                e
        );
    }

    /**
     * HTTP 方法不被允许
     *
     * @param e
     * @return
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ResponseResult> handleHttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException e) {
        return responseException(
                HttpStatus.METHOD_NOT_ALLOWED,
                ExceptionCode.METHOD_NOT_ALLOWED,
                ExceptionInfo.httpMethodNotSupported,
                e.getSupportedHttpMethods(),
                e
        );
    }

    /**
     * 不支持的媒体类型
     *
     * @param e
     * @return
     */
    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ResponseResult> handleHttpMediaTypeNotSupportedException(HttpMediaTypeNotSupportedException e) {
        return responseException(
                HttpStatus.UNSUPPORTED_MEDIA_TYPE,
                ExceptionCode.UNSUPPORTED_MEDIA_TYPE,
                ExceptionInfo.mediaTypeNotSupported,
                null,
                e
        );
    }

    /**
     * 资源不存在
     *
     * @param e
     * @return
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ResponseResult> handleNoResourceFoundException(NoResourceFoundException e) {
        return responseException(
                HttpStatus.NOT_FOUND,
                ExceptionCode.NOT_FOUND_RESOURCE,
                ExceptionInfo.notFoundResource,
                null,
                e
        );
    }

    /**
     * 资源冲突（唯一键约束）
     *
     * @param e
     * @return
     */
    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<ResponseResult> handleDuplicateKeyException(DuplicateKeyException e) {
        return responseException(
                HttpStatus.CONFLICT,
                ExceptionCode.RESOURCE_CONFLICT,
                ExceptionInfo.resourceConflict,
                null,
                e
        );
    }

    /**
     * 数据完整性约束冲突（外键/非空等）
     *
     * @param e
     * @return
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ResponseResult> handleDataIntegrityViolationException(DataIntegrityViolationException e) {
        return responseException(
                HttpStatus.CONFLICT,
                ExceptionCode.DATA_INTEGRITY_VIOLATION,
                ExceptionInfo.dataIntegrityViolation,
                null,
                e
        );
    }

    /**
     * 文件过大
     *
     * @param e
     * @return
     */
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<ResponseResult> handleMaxUploadSizeExceededException(MaxUploadSizeExceededException e) {
        return responseException(
                HttpStatus.PAYLOAD_TOO_LARGE,
                ExceptionCode.FILE_TOO_LARGE,
                ExceptionInfo.fileTooLarge,
                null,
                e
        );
    }

    /**
     * 业务异常处理
     *
     * @param e
     * @return
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ResponseResult> handleBusinessException(BusinessException e, HttpServletRequest request) {
        log.warn("BusinessException at {} {} : {}", request.getMethod(), request.getRequestURI(), e.getMessage());
        return responseException(
                HttpStatus.BAD_REQUEST,
                e.getCode() == null ? ExceptionCode.BUSINESS_ERROR : e.getCode(),
                e.getMessage() == null ? ExceptionInfo.businessException : e.getMessage(),
                e.getMessage(),
                e
        );
    }

    /**
     * 系统异常处理
     *
     * @param e
     * @return
     */
    @ExceptionHandler(SystemException.class)
    public ResponseEntity<ResponseResult> handleSystemException(SystemException e) {
        return responseException(
                HttpStatus.INTERNAL_SERVER_ERROR,
                e.getCode() == null ? ExceptionCode.SYSTEM_ERROR : e.getCode(),
                e.getMessage() == null ? ExceptionInfo.systemException : e.getMessage(),
                null,
                e
        );
    }

    /**
     * 统一异常处理（兜底）
     *
     * @param e
     * @return
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseResult> handleException(Exception e, HttpServletRequest request) {
        log.error("Uncaught at {} {}", request.getMethod(), request.getRequestURI(), e);
        return responseException(
                HttpStatus.INTERNAL_SERVER_ERROR,
                ExceptionCode.INTERNAL_ERROR,
                ExceptionInfo.internalServerError,
                null,
                e
        );
    }

}
