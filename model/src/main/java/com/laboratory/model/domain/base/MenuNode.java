package com.laboratory.model.domain.base;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 菜单节点
 */
@Data
public class MenuNode {

    /**
     * 菜单ID
     */
    private Long id;

    /**
     * 父节点ID（0为根节点）
     */
    private Long parentId;

    /**
     * 类型：0=目录，1=菜单，2=按钮
     */
    private Integer type;

    /**
     * 前端显示标题
     */
    private String title;

    /**
     * 前端显示图标
     */
    private String icon;

    /**
     * 前端路由
     */
    private String path;

    /**
     * 路由参数
     */
    private String query;

    /**
     * 重定向路由
     */
    private String redirect;

    /**
     * 前端组件路径
     */
    private String component;

    /**
     * 权限标识
     */
    private String permission;

    /**
     * 同级排序值
     */
    private Integer orderNum;

    /**
     * 是否显示在菜单：1=显示，0=隐藏
     */
    private Boolean visible;

    /**
     * 前端是否缓存：1=是，0=否
     */
    private Boolean keepAlive;

    /**
     * 是否外链：1=是，0=否
     */
    private Boolean external;

    /**
     * 子菜单
     */
    private List<MenuNode> children = new ArrayList<>();

}
