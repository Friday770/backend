package com.laboratory.infrastructure.mybatis.page;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

/**
 * 分页查询参数
 */
@Data
public class PageQuery {

    /**
     * 当前页码，默认为1
     */
    private Integer pageNum = 1;

    /**
     * 每页数量，默认为10
     */
    private Integer pageSize = 10;

    /**
     * 排序字段
     */
    private String orderByColumn;

    /**
     * 排序方式
     */
    private Boolean isAsc = true;

    /**
     * 每页数量最大限制
     */
    private static final int MAX_PAGE_SIZE = 200;

    /**
     * 构建分页参数
     *
     * @return
     */
    public <T> Page<T> buildPage() {
        /**
         * 当前页码
         */
        int currentPageNum = (pageNum == null || pageNum < 1) ? 1 : pageNum;
        /**
         * 每页数量
         */
        int currentPageSize = (pageSize == null || pageSize < 1) ? 10 : Math.min(pageSize, MAX_PAGE_SIZE);
        Page<T> page = new Page<>(currentPageNum, currentPageSize);
        if (orderByColumn != null) {
            OrderItem orderItem = new OrderItem();
            orderItem.setColumn(orderByColumn);
            orderItem.setAsc(isAsc != null ? isAsc : true);
            page.addOrder(orderItem);
        }
        return page;
    }

}
