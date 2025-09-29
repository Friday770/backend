package com.laboratory.application.security.controller;

import com.laboratory.business.service.IApiService;
import com.laboratory.common.response.ResponseCode;
import com.laboratory.common.response.ResponseInfo;
import com.laboratory.common.response.ResponseResult;
import com.laboratory.infrastructure.mybatis.domain.entity.Api;
import com.laboratory.model.converter.ApiConverter;
import com.laboratory.model.domain.dto.ApiDtoInsert;
import com.laboratory.model.domain.dto.ApiDtoUpdate;
import com.laboratory.model.domain.vo.ApiVo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/apis")
@RequiredArgsConstructor
public class ApiController {

    private final IApiService apiService;

    private final ApiConverter apiConverter;

    /**
     * 获取接口列表
     *
     * @return
     */
    @GetMapping
    @PreAuthorize("hasAuthority('sys:api:view')")
    public ResponseResult listApis() {
        List<ApiVo> apiVoList = apiService.list().stream()
                .map(apiConverter::toApiVo)
                .toList();
        return new ResponseResult(
                ResponseCode.GET_SUCCESS,
                ResponseInfo.GET_SUCCESS,
                apiVoList
        );
    }

    /**
     * 新增接口
     *
     * @param apiDtoInsert
     * @return
     */
    @PostMapping
    @PreAuthorize("hasAuthority('sys:api:add')")
    public ResponseResult addApi(@Validated @RequestBody ApiDtoInsert apiDtoInsert) {
        boolean result = apiService.addApi(apiDtoInsert);
        return new ResponseResult(
                result ? ResponseCode.SAVE_SUCCESS : ResponseCode.SAVE_ERROR,
                result ? ResponseInfo.SAVE_SUCCESS : ResponseInfo.SAVE_ERROR,
                result
        );
    }

    /**
     * 删除接口
     *
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('sys:api:delete')")
    public ResponseResult deleteApiById(@PathVariable Long id) {
        boolean delete = apiService.deleteApiById(id);
        return new ResponseResult(
                delete ? ResponseCode.DELETE_SUCCESS : ResponseCode.DELETE_ERROR,
                delete ? ResponseInfo.DELETE_SUCCESS : ResponseInfo.DELETE_ERROR,
                delete
        );
    }

    /**
     * 修改接口
     *
     * @param id
     * @param apiDtoUpdate
     * @return
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('sys:api:update')")
    public ResponseResult updateApi(@PathVariable Long id, @Validated @RequestBody ApiDtoUpdate apiDtoUpdate) {
        boolean result = apiService.updateApi(id, apiDtoUpdate);
        return new ResponseResult(
                result ? ResponseCode.UPDATE_SUCCESS : ResponseCode.UPDATE_ERROR,
                result ? ResponseInfo.UPDATE_SUCCESS : ResponseInfo.UPDATE_ERROR,
                result
        );
    }

    /**
     * 查询接口
     *
     * @param id 接口ID
     * @return 接口信息
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('sys:api:query')")
    public ResponseResult getApiById(@PathVariable Long id) {
        Api api = apiService.getById(id);
        return new ResponseResult(
                api != null ? ResponseCode.GET_SUCCESS : ResponseCode.GET_ERROR,
                api != null ? ResponseInfo.GET_SUCCESS : ResponseInfo.GET_ERROR,
                api != null ? apiConverter.toApiVo(api) : null
        );
    }

}
