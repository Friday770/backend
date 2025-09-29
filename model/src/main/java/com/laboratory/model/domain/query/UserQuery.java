package com.laboratory.model.domain.query;

import com.laboratory.infrastructure.mybatis.page.PageQuery;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 用户查询参数
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserQuery extends PageQuery {

    /**
     * 用户名
     */
    private String username;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 开始时间
     */
    private LocalDate birthdayStart;

    /**
     * 结束时间
     */
    private LocalDate birthdayEnd;

    /**
     * 性别：0=女，1=男
     */
    private Integer gender;

    /**
     * 身份：1=管理员，2=普通用户
     */
    private Integer identity;

}
