package com.laboratory.application.security.filter;

import com.laboratory.common.constant.CommonConstant;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

/**
 * 链路追踪过滤器
 */
@Slf4j
@Component
public class TraceFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        long startTime = System.currentTimeMillis();
        String traceId = Optional.ofNullable(request.getHeader(CommonConstant.TRACE_ID))
                .filter(StringUtils::hasText)
                .orElse(UUID.randomUUID().toString().replace("-", ""));
        MDC.put("traceId", traceId);
        MDC.put("uri", request.getRequestURI());
        MDC.put("ip", clientIp(request));
        MDC.put("method", request.getMethod());
        response.setHeader(CommonConstant.TRACE_ID, traceId);
        try {
            filterChain.doFilter(request, response);
        } finally {
            MDC.put("latency", String.valueOf(System.currentTimeMillis() - startTime));
            log.info("ACCESS end status={} UA={}", response.getStatus(), Optional.ofNullable(request.getHeader("User-Agent")).orElse("-"));
            MDC.clear();
        }
    }

    /**
     * 获取客户端IP
     *
     * @param request
     * @return
     */
    private String clientIp(HttpServletRequest request) {
        String[] ipHeaders = {"X-Forwarded-For", "X-Real-IP", "Proxy-Client-IP", "WL-Proxy-Client-IP", "HTTP_CLIENT_IP", "HTTP_X_FORWARDED_FOR"};
        for (String h : ipHeaders) {
            String v = request.getHeader(h);
            if (StringUtils.hasText(v) && !"unknown".equalsIgnoreCase(v)) {
                int i = v.indexOf(',');
                return i > 0 ? v.substring(0, i).trim() : v.trim();
            }
        }
        return request.getRemoteAddr();
    }

}
