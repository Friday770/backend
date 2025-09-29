package com.laboratory.business.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.laboratory.business.service.IUserService;
import com.laboratory.common.exception.BusinessException;
import com.laboratory.infrastructure.mybatis.domain.entity.User;
import com.laboratory.infrastructure.mybatis.mapper.UserMapper;
import com.laboratory.infrastructure.mybatis.page.PageResult;
import com.laboratory.model.converter.UserConverter;
import com.laboratory.model.domain.dto.UserDtoInsert;
import com.laboratory.model.domain.dto.UserDtoUpdate;
import com.laboratory.model.domain.query.UserQuery;
import com.laboratory.model.domain.vo.UserVo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

    private final UserConverter userConverter;

    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addUser(UserDtoInsert userDtoInsert) {
        String username = userDtoInsert.getUsername() != null ? userDtoInsert.getUsername().trim() : null;
        String email = userDtoInsert.getEmail() != null ? userDtoInsert.getEmail().trim() : null;
        String phone = userDtoInsert.getPhone() != null ? userDtoInsert.getPhone().trim() : null;
        if (StringUtils.hasText(username) && lambdaQuery().eq(User::getUsername, username).count() > 0) {
            throw new BusinessException(null, "用户名已存在");
        }
        if (StringUtils.hasText(email) && lambdaQuery().eq(User::getEmail, email).count() > 0) {
            throw new BusinessException(null, "邮箱已存在");
        }
        if (StringUtils.hasText(phone) && lambdaQuery().eq(User::getPhone, phone).count() > 0) {
            throw new BusinessException(null, "手机号已存在");
        }
        User user = userConverter.toUser(userDtoInsert);
        user.setUsername(username);
        user.setEmail(email);
        user.setPhone(phone);
        if (StringUtils.hasText(user.getPassword())) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        return save(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateUser(Long id, UserDtoUpdate userDtoUpdate) {
        User databaseUser = getById(id);
        if (databaseUser == null) {
            throw new BusinessException(null, "用户不存在");
        }
        User entityUser = updateUserConvert(id, userDtoUpdate);
        if (StringUtils.hasText(entityUser.getEmail())) {
            Long count = lambdaQuery()
                    .eq(User::getEmail, entityUser.getEmail())
                    .ne(User::getId, id)
                    .count();
            if (count > 0) {
                throw new BusinessException(null, "邮箱已存在");
            }
        }
        if (StringUtils.hasText(entityUser.getPhone())) {
            Long count = lambdaQuery()
                    .eq(User::getPhone, entityUser.getPhone())
                    .ne(User::getId, id)
                    .count();
            if (count > 0) {
                throw new BusinessException(null, "手机号已存在");
            }
        }
        return updateById(entityUser);
    }

    @Override
    public PageResult<UserVo> pageUsers(UserQuery userQuery) {
        IPage<UserVo> voPage = lambdaQuery()
                .like(StringUtils.hasText(userQuery.getUsername()), User::getUsername, userQuery.getUsername())
                .like(StringUtils.hasText(userQuery.getNickname()), User::getNickname, userQuery.getNickname())
                .ge(userQuery.getBirthdayStart() != null, User::getBirthday, userQuery.getBirthdayStart())
                .le(userQuery.getBirthdayEnd() != null, User::getBirthday, userQuery.getBirthdayEnd())
                .eq(userQuery.getGender() != null, User::getGender, userQuery.getGender())
                .eq(userQuery.getIdentity() != null, User::getIdentity, userQuery.getIdentity())
                .page(userQuery.buildPage())
                .convert(userConverter::toUserVo);
        return PageResult.fromPage(voPage);
    }

    /**
     * 转换器
     *
     * @param id
     * @param userDtoUpdate
     * @return
     */
    public User updateUserConvert(Long id, UserDtoUpdate userDtoUpdate) {
        User user = userConverter.toUser(userDtoUpdate);
        user.setId(id);
        return user;
    }

}
