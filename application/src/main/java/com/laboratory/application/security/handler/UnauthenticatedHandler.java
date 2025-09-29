package com.laboratory.application.security.handler;

import com.alibaba.fastjson2.JSON;
import com.laboratory.common.exception.ExceptionCode;
import com.laboratory.common.exception.ExceptionInfo;
import com.laboratory.common.response.ResponseResult;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * URL 级错误处理器
 * 401（未认证）处理器：AuthenticationEntryPoint
 */
@Component
public class UnauthenticatedHandler implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.setCharacterEncoding("utf-8");
        ResponseResult responseResult = new ResponseResult(
                ExceptionCode.UNAUTHENTICATED,
                ExceptionInfo.authenticationException,
                authException.getMessage()
        );
        response.getWriter().write(JSON.toJSONString(responseResult));
    }
}
