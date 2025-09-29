package com.laboratory.application.security.controller;

import com.laboratory.application.security.domain.base.LoginUser;
import com.laboratory.application.security.service.LoginService;
import com.laboratory.common.response.ResponseCode;
import com.laboratory.common.response.ResponseInfo;
import com.laboratory.common.response.ResponseResult;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/login")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    /**
     * 登录
     *
     * @param loginUser
     * @return
     */
    @PostMapping
    public ResponseResult login(@Validated @RequestBody LoginUser loginUser) {
        Map<String, String> result = loginService.login(loginUser);
        return new ResponseResult(
                result.containsKey("token") ? ResponseCode.LOGIN_SUCCESS : ResponseCode.LOGIN_ERROR,
                result.containsKey("token") ? ResponseInfo.LOGIN_SUCCESS : ResponseInfo.LOGIN_ERROR,
                result
        );
    }

}
