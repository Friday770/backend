package com.laboratory.infrastructure.mybatis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.laboratory.infrastructure.mybatis.domain.entity.Menu;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MenuMapper extends BaseMapper<Menu> {

    List<String> selectMenuPermissionsByUserId(@Param("userId") Long userId);

    List<Menu> selectMenusByUserId(@Param("userId") Long userId);

    List<String> selectButtonPermsByUserIdAndPath(@Param("userId") Long userId, @Param("menuPath") String menuPath);

}
