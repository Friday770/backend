package com.laboratory.application.security.filter;

import com.alibaba.fastjson2.JSON;
import com.laboratory.application.security.service.impl.UserDetailsImpl;
import com.laboratory.application.security.util.JwtUtil;
import com.laboratory.common.constant.CommonConstant;
import com.laboratory.common.constant.RedisConstant;
import com.laboratory.common.exception.BusinessException;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.MDC;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Jwt 认证过滤器
 */
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    private final StringRedisTemplate stringRedisTemplate;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = resolveToken(request);
        if (!StringUtils.hasText(token)) {
            filterChain.doFilter(request, response);
            return;
        }
        try {
            if (jwtUtil.isTokenExpired(token)) {
                throw new BusinessException(null, "令牌已过期");
            }
            String userId = jwtUtil.getSubject(token);
            if (!StringUtils.hasText(userId)) {
                throw new BusinessException(null, "令牌已无效");
            }
            String userDetailsInfo = stringRedisTemplate.opsForValue().get(RedisConstant.USER_TOKEN + userId);
            if (!StringUtils.hasText(userDetailsInfo)) {
                throw new BusinessException(null, "用户已注销");
            }
            UserDetailsImpl userDetails = JSON.parseObject(userDetailsInfo, UserDetailsImpl.class);
            if (userDetails == null) {
                throw new BusinessException(null, "登录解析失败");
            }
            if (SecurityContextHolder.getContext().getAuthentication() == null) {
                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
            MDC.put("userId", userDetails.getUser().getId().toString());
            filterChain.doFilter(request, response);
        } catch (ExpiredJwtException e) {
            throw new BusinessException(null, "令牌已过期");
        } catch (JwtException e) {
            throw new BusinessException(null, "令牌非法");
        }
    }

    /**
     * 解析令牌
     *
     * @param request
     * @return
     */
    private String resolveToken(HttpServletRequest request) {
        /**
         * 优先从 Authorization: Bearer xxx
         */
        String authorization = request.getHeader(CommonConstant.AUTHORIZATION);
        if (StringUtils.hasText(authorization) && authorization.startsWith(CommonConstant.BEARER)) {
            return authorization.substring(7);
        }
        /**
         * 兼容自定义头 CommonConstant.TOKEN
         */
        String token = request.getHeader(CommonConstant.TOKEN);
        return StringUtils.hasText(token) ? token : null;
    }

}
