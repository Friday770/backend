package com.laboratory.application.storage.service;

import org.springframework.web.multipart.MultipartFile;

public interface UploadService {

    boolean uploadAvatar(Long userId, MultipartFile file);

    boolean uploadFile(MultipartFile file, String fileType);

}
