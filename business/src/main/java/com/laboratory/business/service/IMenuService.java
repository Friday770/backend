package com.laboratory.business.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.laboratory.infrastructure.mybatis.domain.entity.Menu;
import com.laboratory.model.domain.base.MenuNode;

import java.util.List;

public interface IMenuService extends IService<Menu> {

    List<MenuNode> getUserMenuTree(Long userId, boolean includeButton);

    List<String> getButtonPermissions(Long userId, String menuPath);

}
