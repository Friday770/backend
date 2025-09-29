package com.laboratory.model.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileRecordVo {

    /**
     * 文件ID
     */
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 原始文件名
     */
    private String originalName;

    /**
     * 文件内容类型
     */
    private String contentType;

    /**
     * 文件类型
     */
    private String fileType;

    /**
     * 文件大小
     */
    private Long fileSize;

    /**
     * 存储桶名称
     */
    private String bucketName;

    /**
     * 对象名（唯一）
     */
    private String objectName;

    /**
     * 实体标签
     */
    private String etag;

}
