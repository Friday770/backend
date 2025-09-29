package com.laboratory.business.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.laboratory.business.service.IFileRecordService;
import com.laboratory.common.exception.BusinessException;
import com.laboratory.infrastructure.minio.properties.MinioProperties;
import com.laboratory.infrastructure.minio.util.MinioUtil;
import com.laboratory.infrastructure.mybatis.domain.entity.FileRecord;
import com.laboratory.infrastructure.mybatis.mapper.FileRecordMapper;
import com.laboratory.model.converter.FileRecordConverter;
import com.laboratory.model.domain.vo.FileRecordVo;
import io.minio.*;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
public class FileRecordServiceImpl extends ServiceImpl<FileRecordMapper, FileRecord> implements IFileRecordService {

    private final MinioClient minioClient;

    private final MinioProperties minioProperties;

    private final FileRecordConverter fileRecordConverter;

    @Override
    public List<FileRecordVo> listFileRecordsByMenu(String fileType) {
        return lambdaQuery()
                .eq(FileRecord::getFileType, fileType)
                .list()
                .stream()
                .map(fileRecordConverter::toFileRecordVo)
                .toList();
    }

    @Override
    public ResponseEntity<InputStreamResource> downloadFile(String objectName, boolean isDownload) {
        try {
            StatObjectResponse statObjectResponse = statFile(objectName);
            if (statObjectResponse == null) {
                throw new RuntimeException("文件不存在");
            }
            GetObjectResponse getObjectResponse = minioClient.getObject(
                    GetObjectArgs.builder()
                            .bucket(minioProperties.getBucketName())
                            .object(objectName)
                            .build()
            );
            String contentType = MinioUtil.pickContentType(statObjectResponse.contentType(), objectName);
            long fileSize = statObjectResponse.size();
            String fileName = lambdaQuery().eq(FileRecord::getObjectName, objectName).one().getOriginalName();
            if (isDownload) {
                return ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(contentType))
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                        .contentLength(fileSize)
                        .body(new InputStreamResource(getObjectResponse));
            } else {
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + fileName + "\"")
                        .contentType(MediaType.parseMediaType(contentType))
                        .contentLength(fileSize)
                        .body(new InputStreamResource(getObjectResponse));
            }
        } catch (Exception e) {
            throw new RuntimeException("显示或下载失败: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteFileRecord(Long id) {
        FileRecord fileRecord = getById(id);
        String objectName = fileRecord.getObjectName();
        try {
            minioClient.removeObject(
                    RemoveObjectArgs.builder()
                            .bucket(minioProperties.getBucketName())
                            .object(objectName)
                            .build()
            );
            return removeById(id);
        } catch (Exception e) {
            throw new BusinessException(null, "删除失败");
        }
    }

    /**
     * 获取文件信息
     *
     * @param objectName
     * @return
     */
    private StatObjectResponse statFile(String objectName) {
        try {
            return minioClient.statObject(
                    StatObjectArgs.builder()
                            .bucket(minioProperties.getBucketName())
                            .object(objectName)
                            .build()
            );
        } catch (Exception e) {
            throw new BusinessException(null, "获取文件信息失败");
        }
    }

}
