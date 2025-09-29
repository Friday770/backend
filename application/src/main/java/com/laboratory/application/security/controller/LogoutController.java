package com.laboratory.application.security.controller;

import com.laboratory.application.security.service.LogoutService;
import com.laboratory.common.response.ResponseCode;
import com.laboratory.common.response.ResponseInfo;
import com.laboratory.common.response.ResponseResult;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/logout")
@RequiredArgsConstructor
public class LogoutController {

    private final LogoutService logoutService;

    /**
     * 登出
     *
     * @return 登出结果
     */
    @PostMapping
    public ResponseResult logout() {
        boolean result = logoutService.logout();
        return new ResponseResult(
                result ? ResponseCode.LOGOUT_SUCCESS : ResponseCode.LOGOUT_ERROR,
                result ? ResponseInfo.LOGOUT_SUCCESS : ResponseInfo.LOGOUT_ERROR,
                null
        );
    }

}
