package com.laboratory.application.storage.service.impl;

import com.laboratory.application.security.service.impl.UserDetailsImpl;
import com.laboratory.application.storage.service.UploadService;
import com.laboratory.business.service.IFileRecordService;
import com.laboratory.business.service.IUserService;
import com.laboratory.common.constant.FileTypeConstant;
import com.laboratory.common.exception.BusinessException;
import com.laboratory.infrastructure.minio.properties.MinioProperties;
import com.laboratory.infrastructure.minio.util.MinioUtil;
import com.laboratory.infrastructure.mybatis.domain.entity.FileRecord;
import com.laboratory.infrastructure.mybatis.domain.entity.User;
import io.minio.MinioClient;
import io.minio.ObjectWriteResponse;
import io.minio.PutObjectArgs;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class UploadServiceImpl implements UploadService {

    private final MinioClient minioClient;

    private final MinioProperties minioProperties;

    private final IFileRecordService fileRecordService;

    private final IUserService userService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean uploadAvatar(Long userId, MultipartFile file) {
        try {
            String originalName = file.getOriginalFilename();
            String contentType = MinioUtil.pickContentType(file.getContentType(), originalName);
            String objectName = FileTypeConstant.Avatar + "/" + userId.toString() + "/" + MinioUtil.buildObjectName(originalName);
            String publicUrl = minioProperties.getEndpoint() + "/" + minioProperties.getBucketName() + "/" + objectName;
            /**
             * 存储文件
             */
            ObjectWriteResponse objectWriteResponse = minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(minioProperties.getBucketName())
                            .object(objectName)
                            .contentType(contentType)
                            .stream(file.getInputStream(), file.getSize(), -1)
                            .build()
            );
            /**
             * 存储文件信息
             */
            FileRecord fileRecord = new FileRecord();
            fileRecord.setUserId(userId);
            fileRecord.setOriginalName(originalName);
            fileRecord.setContentType(contentType);
            fileRecord.setFileType(FileTypeConstant.Avatar);
            fileRecord.setFileSize(file.getSize());
            fileRecord.setBucketName(minioProperties.getBucketName());
            fileRecord.setObjectName(objectName);
            fileRecord.setEtag(objectWriteResponse.etag());
            boolean saveFileRecord = fileRecordService.save(fileRecord);
            /**
             * 修改用户头像
             */
            User user = userService.getById(userId);
            user.setAvatar(publicUrl);
            boolean updateById = userService.updateById(user);
            return saveFileRecord && updateById;
        } catch (Exception e) {
            throw new BusinessException(null, "上传失败");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean uploadFile(MultipartFile file, String fileType) {
        try {
            String originalName = file.getOriginalFilename();
            String contentType = MinioUtil.pickContentType(file.getContentType(), originalName);
            String objectName = fileType + "/" + MinioUtil.buildObjectName(originalName);
            ObjectWriteResponse objectWriteResponse = minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(minioProperties.getBucketName())
                            .object(objectName)
                            .contentType(contentType)
                            .stream(file.getInputStream(), file.getSize(), -1)
                            .build()
            );
            UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            FileRecord fileRecord = new FileRecord();
            fileRecord.setUserId(userDetails.getUser().getId());
            fileRecord.setOriginalName(originalName);
            fileRecord.setContentType(contentType);
            fileRecord.setFileType(fileType);
            fileRecord.setFileSize(file.getSize());
            fileRecord.setBucketName(minioProperties.getBucketName());
            fileRecord.setObjectName(objectName);
            fileRecord.setEtag(objectWriteResponse.etag());
            return fileRecordService.save(fileRecord);
        } catch (Exception e) {
            throw new BusinessException(null, "上传失败");
        }
    }

}
