package com.laboratory.infrastructure.mybatis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.laboratory.infrastructure.mybatis.domain.entity.Api;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ApiMapper extends BaseMapper<Api> {

    List<String> selectApiPermissionsByUserId(@Param("userId") Long userId);

    List<Api> selectEnableApis();

}
