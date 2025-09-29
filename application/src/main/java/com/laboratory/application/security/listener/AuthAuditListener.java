package com.laboratory.application.security.listener;

import com.laboratory.application.security.service.impl.UserDetailsImpl;
import com.laboratory.business.service.ILoginLogService;
import com.laboratory.infrastructure.mybatis.domain.entity.LoginLog;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.slf4j.MDC;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AbstractAuthenticationFailureEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Optional;

/**
 * 认证监听
 */
@Component
@RequiredArgsConstructor
public class AuthAuditListener {

    private final ILoginLogService loginLogService;

    /**
     * 认证成功
     *
     * @param authenticationSuccessEvent
     */
    @EventListener
    public void onSuccess(AuthenticationSuccessEvent authenticationSuccessEvent) {
        String username = authenticationSuccessEvent.getAuthentication().getName();
        UserDetailsImpl userDetails = (UserDetailsImpl) authenticationSuccessEvent.getAuthentication().getPrincipal();
        Long userId = userDetails.getUser().getId();
        saveLoginLog(username, userId, 1, null);
    }

    /**
     * 认证失败
     *
     * @param authenticationFailureEvent
     */
    @EventListener
    public void onFailure(AbstractAuthenticationFailureEvent authenticationFailureEvent) {
        String username = authenticationFailureEvent.getAuthentication().getName();
        String reason = authenticationFailureEvent.getException().getMessage();
        saveLoginLog(username, null, 0, reason);
    }

    /**
     * 保存登录日志
     *
     * @param username
     * @param userId
     * @param result
     * @param reason
     */
    private void saveLoginLog(String username, Long userId, Integer result, String reason) {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        LoginLog loginLog = new LoginLog();
        loginLog.setTraceId(MDC.get("traceId"));
        loginLog.setUsername(username);
        loginLog.setUserId(userId);
        loginLog.setLoginIp(Optional.ofNullable(MDC.get("ip")).orElse(request.getRemoteAddr()));
        loginLog.setUserAgent(request.getHeader("User-Agent"));
        loginLog.setResult(result);
        loginLog.setReason(reason);
        loginLogService.save(loginLog);
    }

}
