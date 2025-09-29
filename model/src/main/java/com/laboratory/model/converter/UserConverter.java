package com.laboratory.model.converter;

import com.laboratory.common.enums.GenderEnum;
import com.laboratory.common.enums.IdentityEnum;
import com.laboratory.common.enums.StatusEnum;
import com.laboratory.infrastructure.mybatis.domain.entity.User;
import com.laboratory.model.domain.dto.UserDtoInsert;
import com.laboratory.model.domain.dto.UserDtoUpdate;
import com.laboratory.model.domain.vo.UserVo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

/**
 * 用户转换器
 */
@Mapper(componentModel = "spring", imports = {GenderEnum.class, IdentityEnum.class, StatusEnum.class})
public interface UserConverter {

    User toUser(UserDtoInsert userDtoInsert);

    User toUser(UserDtoUpdate userDtoUpdate);

    @Mappings({
            @Mapping(target = "genderText", expression = "java(GenderEnum.textOf(user.getGender()))"),
            @Mapping(target = "identityText", expression = "java(IdentityEnum.textOf(user.getIdentity()))"),
            @Mapping(target = "statusText", expression = "java(StatusEnum.textOf(user.getStatus()))")
    })
    UserVo toUserVo(User user);

}
