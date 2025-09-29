package com.laboratory.application.security.controller;

import com.laboratory.application.security.service.impl.UserDetailsImpl;
import com.laboratory.business.service.IMenuService;
import com.laboratory.common.response.ResponseCode;
import com.laboratory.common.response.ResponseInfo;
import com.laboratory.common.response.ResponseResult;
import com.laboratory.model.domain.base.MenuNode;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/menus")
@RequiredArgsConstructor
public class MenuController {

    private final IMenuService menuService;

    /**
     * 获取用户菜单树
     *
     * @param userDetails
     * @param includeButton
     * @return
     */
    @GetMapping("/tree")
    public ResponseResult getMenuTree(@AuthenticationPrincipal UserDetailsImpl userDetails,
                                      @RequestParam(value = "includeButton", defaultValue = "false") boolean includeButton) {
        List<MenuNode> menuTree = menuService.getUserMenuTree(userDetails.getUser().getId(), includeButton);
        return new ResponseResult(
                ResponseCode.GET_SUCCESS,
                ResponseInfo.GET_MENU_TREE_SUCCESS,
                menuTree
        );
    }

    /**
     * 获取按钮权限
     *
     * @param userDetails
     * @param menuPath
     * @return
     */
    @GetMapping("/button-permissions")
    public ResponseResult getButtonPermissions(@AuthenticationPrincipal UserDetailsImpl userDetails,
                                               @RequestParam(value = "menuPath") String menuPath) {
        List<String> buttonPermissions = menuService.getButtonPermissions(userDetails.getUser().getId(), menuPath);
        return new ResponseResult(
                ResponseCode.GET_SUCCESS,
                ResponseInfo.GET_BUTTON_PERMISSIONS_SUCCESS,
                buttonPermissions
        );
    }

}
