package com.laboratory.application.security.service.impl;

import com.alibaba.fastjson2.JSON;
import com.laboratory.application.security.domain.base.LoginUser;
import com.laboratory.application.security.service.LoginService;
import com.laboratory.application.security.util.JwtUtil;
import com.laboratory.common.constant.CommonConstant;
import com.laboratory.common.constant.RedisConstant;
import com.laboratory.common.exception.BusinessException;
import com.laboratory.common.exception.ExceptionCode;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

    private final AuthenticationManager authenticationManager;

    private final JwtUtil jwtUtil;

    private final StringRedisTemplate stringRedisTemplate;

    @Override
    public Map<String, String> login(LoginUser loginUser) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(loginUser.getUsername(), loginUser.getPassword());
        Authentication authenticate;
        try {
            /**
             * 认证登录
             */
            authenticate = authenticationManager.authenticate(authenticationToken);
        } catch (AuthenticationException e) {
            throw new BusinessException(ExceptionCode.UNAUTHENTICATED, "用户名或密码错误");
        }
        /**
         * 获取用户信息
         */
        UserDetailsImpl userDetails = (UserDetailsImpl) authenticate.getPrincipal();
        String userId = userDetails.getUser().getId().toString();
        String token = jwtUtil.generateToken(userId);
        Long expireMillis = jwtUtil.getExpireMillis();
        stringRedisTemplate.opsForValue().set(RedisConstant.USER_TOKEN + userId, JSON.toJSONString(userDetails), expireMillis, TimeUnit.MILLISECONDS);
        return Map.of(CommonConstant.TOKEN, token);
    }

}
