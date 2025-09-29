package com.laboratory.application.security.service;

import java.util.Set;

public interface AuthorityService {

    Set<String> getAuthorities(Long userId);

}
