package com.laboratory.common.response;

/**
 * 响应信息
 */
public final class ResponseInfo {

    private ResponseInfo() {
    }

    /**
     * 成功消息
     */
    public static final String SAVE_SUCCESS = "保存成功";
    public static final String DELETE_SUCCESS = "删除成功";
    public static final String UPDATE_SUCCESS = "更新成功";
    public static final String GET_SUCCESS = "获取成功";
    public static final String LOGIN_SUCCESS = "登录成功";
    public static final String LOGOUT_SUCCESS = "退出成功";
    public static final String UPLOAD_SUCCESS = "上传成功";
    public static final String GET_MENU_TREE_SUCCESS = "获取菜单树成功";
    public static final String GET_BUTTON_PERMISSIONS_SUCCESS = "获取按钮权限成功";

    /**
     * 错误消息
     */
    public static final String SAVE_ERROR = "保存失败";
    public static final String DELETE_ERROR = "删除失败";
    public static final String UPDATE_ERROR = "更新失败";
    public static final String GET_ERROR = "获取失败";
    public static final String LOGIN_ERROR = "登录失败";
    public static final String LOGOUT_ERROR = "退出失败";
    public static final String UPLOAD_ERROR = "上传失败";

}
