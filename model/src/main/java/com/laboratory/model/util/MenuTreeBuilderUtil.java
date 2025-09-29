package com.laboratory.model.util;

import com.laboratory.infrastructure.mybatis.domain.entity.Menu;
import com.laboratory.model.domain.base.MenuNode;

import java.util.*;

/**
 * 菜单树构建工具类
 */
public class MenuTreeBuilderUtil {

    /**
     * 构建菜单树
     *
     * @param nodes 菜单节点列表
     * @return 菜单树
     */
    public static List<MenuNode> build(List<Menu> nodes) {
        /**
         * 菜单节点映射
         */
        Map<Long, MenuNode> map = new LinkedHashMap<>();
        for (Menu menu : nodes) {
            MenuNode menuNode = getMenuNode(menu);
            map.put(menu.getId(), menuNode);
        }
        /**
         * 构建树形结构
         */
        List<MenuNode> roots = new ArrayList<>();
        for (MenuNode menuNode : map.values()) {
            if (menuNode.getParentId() == null || !map.containsKey(menuNode.getParentId())) {
                roots.add(menuNode);
            } else {
                map.get(menuNode.getParentId()).getChildren().add(menuNode);
            }
        }
        /**
         * 递归排序
         */
        Comparator<MenuNode> comparator = Comparator
                .comparing(MenuNode::getOrderNum, Comparator.nullsLast(Integer::compareTo))
                .thenComparing(MenuNode::getId);
        roots.forEach(menuNode -> sortRecursively(menuNode, comparator)); // 每个节点的子节点排序
        roots.sort(comparator); // 根节点排序
        return roots;
    }

    /**
     * 获取菜单节点
     */
    private static MenuNode getMenuNode(Menu menu) {
        MenuNode menuNode = new MenuNode();
        menuNode.setId(menu.getId());
        menuNode.setParentId(nullIfZero(menu.getParentId()));
        menuNode.setType(menu.getType());
        menuNode.setTitle(menu.getTitle());
        menuNode.setIcon(menu.getIcon());
        menuNode.setPath(menu.getPath());
        menuNode.setQuery(menu.getQuery());
        menuNode.setRedirect(menu.getRedirect());
        menuNode.setComponent(menu.getComponent());
        menuNode.setPermission(menu.getPermission());
        menuNode.setOrderNum(menu.getOrderNum() == null ? 0 : menu.getOrderNum());
        menuNode.setVisible(menu.getVisible() != null && menu.getVisible() == 1);
        menuNode.setKeepAlive(menu.getKeepAlive() != null && menu.getKeepAlive() == 1);
        menuNode.setExternal(menu.getExternal() != null && menu.getExternal() == 1);
        return menuNode;
    }

    /**
     * 将0转换成null
     */
    private static Long nullIfZero(Long value) {
        return value == 0 ? null : value;
    }

    /**
     * 递归排序
     */
    private static void sortRecursively(MenuNode menuNode, Comparator<MenuNode> comparator) {
        if (menuNode.getChildren() != null && !menuNode.getChildren().isEmpty()) {
            menuNode.getChildren().forEach(child -> sortRecursively(child, comparator));
            menuNode.getChildren().sort(comparator);
        }
    }

}
