package com.laboratory.model.converter;

import com.laboratory.common.enums.AuthTypeEnum;
import com.laboratory.common.enums.StatusEnum;
import com.laboratory.infrastructure.mybatis.domain.entity.Api;
import com.laboratory.model.domain.dto.ApiDtoInsert;
import com.laboratory.model.domain.dto.ApiDtoUpdate;
import com.laboratory.model.domain.vo.ApiVo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

/**
 * 接口转换器
 */
@Mapper(componentModel = "spring", imports = {AuthTypeEnum.class, StatusEnum.class})
public interface ApiConverter {

    Api toApi(ApiDtoInsert apiDtoInsert);

    Api toApi(ApiDtoUpdate apiDtoUpdate);

    @Mappings({
            @Mapping(target = "authTypeText", expression = "java(AuthTypeEnum.textOf(api.getAuthType()))"),
            @Mapping(target = "statusText", expression = "java(StatusEnum.textOf(api.getStatus()))")
    })
    ApiVo toApiVo(Api api);

}
