package com.laboratory.business.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.laboratory.business.service.IApiService;
import com.laboratory.common.event.ApiRulesChangedEvent;
import com.laboratory.infrastructure.mybatis.domain.entity.Api;
import com.laboratory.infrastructure.mybatis.mapper.ApiMapper;
import com.laboratory.model.converter.ApiConverter;
import com.laboratory.model.domain.dto.ApiDtoInsert;
import com.laboratory.model.domain.dto.ApiDtoUpdate;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
public class ApiServiceImpl extends ServiceImpl<ApiMapper, Api> implements IApiService {

    private final ApiConverter apiConverter;

    private final ApplicationEventPublisher applicationEventPublisher;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addApi(ApiDtoInsert apiDtoInsert) {
        Api api = apiConverter.toApi(apiDtoInsert);
        boolean save = save(api);
        if (save) {
            applicationEventPublisher.publishEvent(new ApiRulesChangedEvent("新增接口"));
        }
        return save;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteApiById(Long id) {
        boolean removeById = removeById(id);
        if (removeById) {
            applicationEventPublisher.publishEvent(new ApiRulesChangedEvent("删除接口"));
        }
        return removeById;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateApi(Long id, ApiDtoUpdate apiDtoUpdate) {
        Api api = apiConverter.toApi(apiDtoUpdate);
        api.setId(id);
        boolean update = updateById(api);
        if (update) {
            applicationEventPublisher.publishEvent(new ApiRulesChangedEvent("修改接口"));
        }
        return update;
    }

}
