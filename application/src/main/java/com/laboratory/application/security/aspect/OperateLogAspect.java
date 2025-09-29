package com.laboratory.application.security.aspect;

import com.alibaba.fastjson2.JSON;
import com.laboratory.business.service.IOperateLogService;
import com.laboratory.common.annotation.OperateLogAnnotation;
import com.laboratory.infrastructure.mybatis.domain.entity.OperateLog;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.MDC;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Optional;

/**
 * 操作日志切面
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class OperateLogAspect {

    private final IOperateLogService operateLogService;

    @Around("@annotation(operateLogAnnotation)")
    public Object around(ProceedingJoinPoint joinPoint, OperateLogAnnotation operateLogAnnotation) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = null;
        Throwable error = null;
        try {
            result = joinPoint.proceed();
            return result;
        } catch (Throwable e) {
            error = e;
            throw e;
        } finally {
            HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
            MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
            OperateLog operateLog = new OperateLog();
            operateLog.setTraceId(MDC.get("traceId"));
            operateLog.setUserId(Optional.ofNullable(MDC.get("userId")).map(Long::valueOf).orElse(null));
            operateLog.setUsername(SecurityContextHolder.getContext().getAuthentication().getName());
            operateLog.setModule(operateLogAnnotation.module());
            operateLog.setAction(operateLogAnnotation.action());
            operateLog.setMethod(methodSignature.getDeclaringTypeName() + "." + methodSignature.getName() + "()");
            operateLog.setRequestIp(Optional.ofNullable(MDC.get("ip")).orElse(request.getRemoteAddr()));
            operateLog.setRequestUrl(request.getRequestURI());
            if (operateLogAnnotation.saveRequestParam()) {
                try {
                    operateLog.setRequestParam(JSON.toJSONString(joinPoint.getArgs()));
                } catch (Exception e) {
                    operateLog.setRequestParam("参数序列化失败");
                }
            }
            operateLog.setRequestMethod(request.getMethod());
            operateLog.setResult(error == null ? 1 : 0);
            operateLog.setErrorMsg(error == null ? "" : error.getMessage());
            operateLog.setCostMs((int) (System.currentTimeMillis() - startTime));
            operateLogService.addOperateLog(operateLog);
        }
    }

}
