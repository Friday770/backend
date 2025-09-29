package com.laboratory.model.converter;

import com.laboratory.infrastructure.mybatis.domain.entity.FileRecord;
import com.laboratory.model.domain.vo.FileRecordVo;
import org.mapstruct.Mapper;

/**
 * 文件记录转换器
 */
@Mapper(componentModel = "spring")
public interface FileRecordConverter {

    FileRecordVo toFileRecordVo(FileRecord fileRecord);

}
