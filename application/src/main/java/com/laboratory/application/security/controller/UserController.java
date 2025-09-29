package com.laboratory.application.security.controller;

import com.laboratory.application.security.domain.dto.UserDtoResetPassword;
import com.laboratory.application.security.domain.dto.UserDtoUpdateAvatar;
import com.laboratory.application.security.domain.dto.UserDtoUpdatePassword;
import com.laboratory.application.security.service.impl.UserDetailsImpl;
import com.laboratory.business.service.IUserService;
import com.laboratory.common.annotation.OperateLogAnnotation;
import com.laboratory.common.response.ResponseCode;
import com.laboratory.common.response.ResponseInfo;
import com.laboratory.common.response.ResponseResult;
import com.laboratory.infrastructure.mybatis.domain.entity.User;
import com.laboratory.infrastructure.mybatis.page.PageResult;
import com.laboratory.model.converter.UserConverter;
import com.laboratory.model.domain.dto.*;
import com.laboratory.model.domain.query.UserQuery;
import com.laboratory.model.domain.vo.UserVo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final IUserService userService;

    private final UserConverter userConverter;

    /**
     * 获取当前用户信息
     *
     * @param userDetails
     * @return
     */
    @GetMapping("/me")
    @OperateLogAnnotation(module = "用户管理", action = "获取当前用户信息")
    public ResponseResult getMe(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        User user = userService.getById(userDetails.getUser().getId());
        UserVo userVo = userConverter.toUserVo(user);
        return new ResponseResult(
                ResponseCode.GET_SUCCESS,
                ResponseInfo.GET_SUCCESS,
                userVo
        );
    }

    /**
     * 修改当前用户信息
     *
     * @param userDtoUpdate
     * @return
     */
    @PutMapping("/me")
    public ResponseResult updateMe(@AuthenticationPrincipal UserDetailsImpl userDetails,
                                   @Validated @RequestBody UserDtoUpdate userDtoUpdate) {
        // TODO 修改当前用户信息
        return new ResponseResult();
    }

    /**
     * 修改当前用户密码
     *
     * @param userDtoUpdatePassword
     * @return
     */
    @PutMapping("/me/password")
    public ResponseResult updatePassword(@AuthenticationPrincipal UserDetailsImpl userDetails,
                                         @Validated @RequestBody UserDtoUpdatePassword userDtoUpdatePassword) {
        // TODO 修改当前用户密码
        return new ResponseResult();
    }

    /**
     * 获取用户列表
     *
     * @return
     */
    @GetMapping
    @PreAuthorize("hasAuthority('sys:user:view')")
    public ResponseResult listUsers() {
        List<UserVo> userVoList = userService.list().stream()
                .map(userConverter::toUserVo)
                .toList();
        return new ResponseResult(
                ResponseCode.GET_SUCCESS,
                ResponseInfo.GET_SUCCESS,
                userVoList
        );
    }

    /**
     * 新增用户
     *
     * @param userDtoInsert
     * @return
     */
    @PostMapping
    @PreAuthorize("hasAuthority('sys:user:add')")
    public ResponseResult addUser(@Validated @RequestBody UserDtoInsert userDtoInsert) {
        boolean save = userService.addUser(userDtoInsert);
        return new ResponseResult(
                save ? ResponseCode.SAVE_SUCCESS : ResponseCode.SAVE_ERROR,
                save ? ResponseInfo.SAVE_SUCCESS : ResponseInfo.SAVE_ERROR,
                save
        );
    }

    /**
     * 删除用户
     *
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('sys:user:delete')")
    public ResponseResult deleteUserById(@PathVariable Long id) {
        boolean delete = userService.removeById(id);
        return new ResponseResult(
                delete ? ResponseCode.DELETE_SUCCESS : ResponseCode.DELETE_ERROR,
                delete ? ResponseInfo.DELETE_SUCCESS : ResponseInfo.DELETE_ERROR,
                delete
        );
    }

    /**
     * 修改用户
     *
     * @param id
     * @param userDtoUpdate
     * @return
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('sys:user:update')")
    @OperateLogAnnotation(module = "用户管理", action = "修改用户")
    public ResponseResult updateUser(@PathVariable Long id, @Validated @RequestBody UserDtoUpdate userDtoUpdate) {
        boolean update = userService.updateUser(id, userDtoUpdate);
        return new ResponseResult(
                update ? ResponseCode.UPDATE_SUCCESS : ResponseCode.UPDATE_ERROR,
                update ? ResponseInfo.UPDATE_SUCCESS : ResponseInfo.UPDATE_ERROR,
                update
        );
    }

    /**
     * 修改用户头像
     *
     * @param id
     * @param userDtoUpdateAvatar
     * @return
     */
    @PutMapping("/{id}/avatar")
    @PreAuthorize("hasAuthority('sys:user:update')")
    public ResponseResult updateUserAvatar(@PathVariable Long id,
                                           @Validated @RequestBody UserDtoUpdateAvatar userDtoUpdateAvatar) {
        // TODO 修改用户头像
        return new ResponseResult();
    }

    /**
     * 重置用户密码
     *
     * @param id
     * @param userDtoResetPassword
     * @return
     */
    @PutMapping("/{id}/password")
    @PreAuthorize("hasAuthority('sys:user:update')")
    public ResponseResult updateUserPassword(@PathVariable Long id,
                                             @Validated @RequestBody UserDtoResetPassword userDtoResetPassword) {
        // TODO 重置用户密码
        return new ResponseResult();
    }

    /**
     * 查询用户
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('sys:user:query')")
    public ResponseResult getUserById(@PathVariable Long id) {
        User user = userService.getById(id);
        return new ResponseResult(
                user != null ? ResponseCode.GET_SUCCESS : ResponseCode.GET_ERROR,
                user != null ? ResponseInfo.GET_SUCCESS : ResponseInfo.GET_ERROR,
                user != null ? userConverter.toUserVo(user) : null
        );
    }

    /**
     * 分页查询用户
     *
     * @param userQuery
     * @return
     */
    @GetMapping("/page")
    public ResponseResult pageUsers(@ModelAttribute UserQuery userQuery) {
        PageResult<UserVo> pageResult = userService.pageUsers(userQuery);
        return new ResponseResult(
                ResponseCode.GET_SUCCESS,
                ResponseInfo.GET_SUCCESS,
                pageResult
        );
    }

}
