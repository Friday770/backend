package com.laboratory.business.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.laboratory.infrastructure.mybatis.domain.entity.Api;
import com.laboratory.model.domain.dto.ApiDtoInsert;
import com.laboratory.model.domain.dto.ApiDtoUpdate;

public interface IApiService extends IService<Api> {

    boolean addApi(ApiDtoInsert apiDtoInsert);

    boolean deleteApiById(Long id);

    boolean updateApi(Long id, ApiDtoUpdate apiDtoUpdate);

}
