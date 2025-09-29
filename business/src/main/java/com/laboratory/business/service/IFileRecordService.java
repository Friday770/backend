package com.laboratory.business.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.laboratory.infrastructure.mybatis.domain.entity.FileRecord;
import com.laboratory.model.domain.vo.FileRecordVo;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IFileRecordService extends IService<FileRecord> {

    List<FileRecordVo> listFileRecordsByMenu(String fileType);

    ResponseEntity<InputStreamResource> downloadFile(String objectName, boolean isDownload);

    boolean deleteFileRecord(Long id);

}
