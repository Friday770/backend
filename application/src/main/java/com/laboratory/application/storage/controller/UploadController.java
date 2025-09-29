package com.laboratory.application.storage.controller;

import com.laboratory.application.security.service.impl.UserDetailsImpl;
import com.laboratory.application.storage.service.UploadService;
import com.laboratory.common.response.ResponseCode;
import com.laboratory.common.response.ResponseInfo;
import com.laboratory.common.response.ResponseResult;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/upload")
@RequiredArgsConstructor
public class UploadController {

    private final UploadService uploadService;

    /**
     * 上传头像
     *
     * @param userDetails
     * @param file
     * @return
     */
    @PostMapping(value = "/avatar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseResult uploadAvatar(@AuthenticationPrincipal UserDetailsImpl userDetails,
                                       @RequestParam("file") MultipartFile file) {
        boolean result = uploadService.uploadAvatar(userDetails.getUser().getId(), file);
        return new ResponseResult(
                result ? ResponseCode.UPLOAD_SUCCESS : ResponseCode.UPLOAD_ERROR,
                result ? ResponseInfo.UPLOAD_SUCCESS : ResponseInfo.UPLOAD_ERROR,
                result
        );
    }

    /**
     * 上传文件
     *
     * @param file
     * @param fileType
     * @return
     */
    @PostMapping(value = "/file", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseResult uploadFile(@RequestParam("file") MultipartFile file, @RequestParam("fileType") String fileType) {
        boolean result = uploadService.uploadFile(file, fileType);
        return new ResponseResult(
                result ? ResponseCode.UPLOAD_SUCCESS : ResponseCode.UPLOAD_ERROR,
                result ? ResponseInfo.UPLOAD_SUCCESS : ResponseInfo.UPLOAD_ERROR,
                result
        );
    }

}
