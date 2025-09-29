package com.laboratory.application.storage.controller;

import com.laboratory.business.service.IFileRecordService;
import com.laboratory.common.response.ResponseCode;
import com.laboratory.common.response.ResponseInfo;
import com.laboratory.common.response.ResponseResult;
import com.laboratory.model.converter.FileRecordConverter;
import com.laboratory.model.domain.vo.FileRecordVo;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fileRecord")
@RequiredArgsConstructor
public class FileRecordController {

    private final IFileRecordService fileRecordService;

    private final FileRecordConverter fileRecordConverter;

    /**
     * 获取文件记录列表
     *
     * @return
     */
    @GetMapping
    @PreAuthorize("hasAuthority('sys:fileRecord:view')")
    public ResponseResult listFileRecords() {
        List<FileRecordVo> fileRecordVoList = fileRecordService.list().stream()
                .map(fileRecordConverter::toFileRecordVo)
                .toList();
        return new ResponseResult(
                ResponseCode.GET_SUCCESS,
                ResponseInfo.GET_SUCCESS,
                fileRecordVoList
        );
    }

    /**
     * 根据文件类型获取文件记录
     *
     * @param fileType 文件类型
     * @return 文件记录列表
     */
    @GetMapping("/fileType")
    public ResponseResult listFileRecordsByMenu(@RequestParam("fileType") String fileType) {
        List<FileRecordVo> fileRecordList = fileRecordService.listFileRecordsByMenu(fileType);
        return new ResponseResult(
                fileRecordList != null ? ResponseCode.GET_SUCCESS : ResponseCode.GET_ERROR,
                fileRecordList != null ? ResponseInfo.GET_SUCCESS : ResponseInfo.GET_ERROR,
                fileRecordList
        );
    }

    /**
     * 预览文件
     *
     * @param objectName
     * @return
     */
    @GetMapping("/view")
    public ResponseEntity<InputStreamResource> viewFile(@RequestParam("objectName") String objectName) {
        return fileRecordService.downloadFile(objectName, false);
    }

    /**
     * 下载文件
     *
     * @param objectName
     * @return
     */
    @GetMapping("/download")
    public ResponseEntity<InputStreamResource> downloadFile(@RequestParam("objectName") String objectName) {
        return fileRecordService.downloadFile(objectName, true);
    }

    /**
     * 删除文件
     *
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('sys:fileRecord:delete')")
    public ResponseResult deleteFileRecord(@PathVariable Long id) {
        boolean result = fileRecordService.deleteFileRecord(id);
        return new ResponseResult(
                result ? ResponseCode.DELETE_SUCCESS : ResponseCode.DELETE_ERROR,
                result ? ResponseInfo.DELETE_SUCCESS : ResponseInfo.DELETE_ERROR,
                result
        );
    }

}
