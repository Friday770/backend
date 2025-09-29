package com.laboratory.application.security.service;


import com.laboratory.application.security.domain.base.LoginUser;

import java.util.Map;

public interface LoginService {

    Map<String, String> login(LoginUser loginUser);

}
