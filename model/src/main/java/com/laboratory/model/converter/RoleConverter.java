package com.laboratory.model.converter;

import com.laboratory.common.enums.StatusEnum;
import com.laboratory.infrastructure.mybatis.domain.entity.Role;
import com.laboratory.model.domain.dto.RoleDtoInsert;
import com.laboratory.model.domain.dto.RoleDtoUpdate;
import com.laboratory.model.domain.vo.RoleVo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

/**
 * 角色转换器
 */
@Mapper(componentModel = "spring", imports = {StatusEnum.class})
public interface RoleConverter {

    Role toRole(RoleDtoInsert roleDtoInsert);

    Role toRole(RoleDtoUpdate roleDtoUpdate);

    @Mappings({
            @Mapping(target = "statusText", expression = "java(StatusEnum.textOf(role.getStatus()))")
    })
    RoleVo toRoleVo(Role role);

}
