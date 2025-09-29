package com.laboratory.application.security.service.impl;

import com.laboratory.application.security.service.LogoutService;
import com.laboratory.common.constant.CommonConstant;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogoutServiceImpl implements LogoutService {

    private final StringRedisTemplate stringRedisTemplate;

    @Override
    public boolean logout() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        Boolean delete = stringRedisTemplate.delete(CommonConstant.TOKEN + userDetails.getUser().getId());
        SecurityContextHolder.clearContext();
        return Boolean.TRUE.equals(delete);
    }

}
