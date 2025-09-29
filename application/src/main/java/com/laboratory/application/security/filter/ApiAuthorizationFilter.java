package com.laboratory.application.security.filter;

import com.laboratory.application.security.cache.ApiRuleCache;
import com.laboratory.application.security.handler.UnauthenticatedHandler;
import com.laboratory.application.security.handler.UnauthorizedHandler;
import com.laboratory.infrastructure.mybatis.domain.entity.Api;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * 接口权限过滤器
 */
@Component
@RequiredArgsConstructor
public class ApiAuthorizationFilter extends OncePerRequestFilter {

    private final ApiRuleCache apiRuleCache;

    private final UnauthenticatedHandler unauthenticatedHandler;

    private final UnauthorizedHandler unauthorizedHandler;

    private static final List<String> SWAGGER_WHITELIST = List.of("/v3/api-docs", "/swagger-ui");

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        if ((HttpMethod.OPTIONS.name()).equalsIgnoreCase(request.getMethod())) {
            filterChain.doFilter(request, response);
            return;
        }
        for (String path : SWAGGER_WHITELIST) {
            if (request.getRequestURI().contains(path)) {
                filterChain.doFilter(request, response);
                return;
            }
        }
        String method = request.getMethod();
        String requestURI = request.getRequestURI();
        Optional<Api> optionalApi = apiRuleCache.match(method, requestURI);
        if (optionalApi.isEmpty()) {
            unauthorizedHandler.handle(request, response, new AccessDeniedException("无规则：" + method + " " + requestURI));
            return;
        }
        Api rule = optionalApi.get();
        /**
         * 鉴权类型
         */
        Integer authType = rule.getAuthType();
        /**
         * 权限标识
         */
        String permission = rule.getPermission();
        try {
            switch (authType != null ? authType : 1) {
                case 3 -> { // 匿名（完全开放）
                    filterChain.doFilter(request, response);
                    return;
                }
                case 1 -> { // 登录即可访问
                    if (isAuthenticated()) {
                        filterChain.doFilter(request, response);
                        return;
                    }
                    unauthenticatedHandler.commence(request, response, new InsufficientAuthenticationException("未登录"));
                    return;
                }
                case 2 -> { // 需要权限访问
                    if (!isAuthenticated()) {
                        unauthenticatedHandler.commence(request, response, new InsufficientAuthenticationException("未登录"));
                        return;
                    }
                    if (permission == null || permission.isBlank() || hasAuthority(permission)) {
                        filterChain.doFilter(request, response);
                        return;
                    }
                    unauthorizedHandler.handle(request, response, new AccessDeniedException("无权限"));
                    return;
                }
                default -> unauthorizedHandler.handle(request, response, new AccessDeniedException("鉴权类型错误"));
            }
        } catch (Exception e) {
            unauthorizedHandler.handle(request, response, new AccessDeniedException("认证错误", e));
        }
    }

    /**
     * 验证用户是否已登录
     */
    private boolean isAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken);
    }

    /**
     * 验证用户是否有权限
     */
    private boolean hasAuthority(String authority) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return false;
        }
        return authentication.getAuthorities().stream()
                .anyMatch(grantedAuthority -> authority.equals(grantedAuthority.getAuthority()));
    }

}
