package com.laboratory.application.security.service.impl;

import com.alibaba.fastjson2.annotation.JSONField;
import com.laboratory.infrastructure.mybatis.domain.entity.User;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * 用户详情
 */
@Data
@NoArgsConstructor
public class UserDetailsImpl implements UserDetails {

    private User user;

    private Set<String> grantedAuthorities;

    @JSONField(serialize = false)
    private List<SimpleGrantedAuthority> simpleGrantedAuthorities;

    public UserDetailsImpl(User user, Set<String> grantedAuthorities) {
        this.user = user;
        this.grantedAuthorities = grantedAuthorities;
    }

    /**
     * 用户权限
     *
     * @return
     */
    @Override
    @JSONField(serialize = false)
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (simpleGrantedAuthorities != null) {
            return simpleGrantedAuthorities;
        }
        simpleGrantedAuthorities = grantedAuthorities.stream()
                .map(SimpleGrantedAuthority::new)
                .toList();
        return simpleGrantedAuthorities;
    }

    /**
     * 用户账号
     *
     * @return
     */
    @Override
    public String getUsername() {
        return user.getUsername();
    }

    /**
     * 用户密码
     *
     * @return
     */
    @Override
    public String getPassword() {
        return user.getPassword();
    }

    /**
     * 账号是否有效
     *
     * @return
     */
    @Override
    public boolean isEnabled() {
        return user != null && Integer.valueOf(1).equals(user.getStatus()) && user.getDeleted() == 0;
    }

}
