package com.laboratory.infrastructure.mybatis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.laboratory.infrastructure.mybatis.domain.entity.Role;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface RoleMapper extends BaseMapper<Role> {

    List<String> selectRoleCodesByUserId(@Param("userId") Long userId);

}
