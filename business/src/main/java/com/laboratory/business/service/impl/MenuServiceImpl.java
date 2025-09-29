package com.laboratory.business.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.laboratory.business.service.IMenuService;
import com.laboratory.infrastructure.mybatis.domain.entity.Menu;
import com.laboratory.infrastructure.mybatis.mapper.MenuMapper;
import com.laboratory.model.domain.base.MenuNode;
import com.laboratory.model.util.MenuTreeBuilderUtil;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements IMenuService {

    private final MenuMapper menuMapper;

    @Override
    public List<MenuNode> getUserMenuTree(Long userId, boolean includeButton) {
        List<Menu> menus = menuMapper.selectMenusByUserId(userId);
        if (!includeButton) {
            menus = menus.stream()
                    .filter(menu -> menu.getType() != null && menu.getType() != 2)
                    .toList();
        }
        return MenuTreeBuilderUtil.build(menus);
    }

    @Override
    public List<String> getButtonPermissions(Long userId, String menuPath) {
        return menuMapper.selectButtonPermsByUserIdAndPath(userId, menuPath);
    }

}
