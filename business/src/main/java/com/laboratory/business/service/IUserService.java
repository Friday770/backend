package com.laboratory.business.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.laboratory.infrastructure.mybatis.domain.entity.User;
import com.laboratory.infrastructure.mybatis.page.PageResult;
import com.laboratory.model.domain.dto.UserDtoInsert;
import com.laboratory.model.domain.dto.UserDtoUpdate;
import com.laboratory.model.domain.query.UserQuery;
import com.laboratory.model.domain.vo.UserVo;

public interface IUserService extends IService<User> {

    boolean addUser(UserDtoInsert userDtoInsert);

    boolean updateUser(Long id, UserDtoUpdate userDtoUpdate);

    PageResult<UserVo> pageUsers(UserQuery userQuery);

}
