package com.laboratory.infrastructure.minio.util;

import org.springframework.http.MediaType;

import java.io.File;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Minio 工具类
 */
public class MinioUtil {

    /**
     * 生成对象名
     *
     * @param fileName
     * @return
     */
    public static String buildObjectName(String fileName) {
        String date = LocalDate.now().toString();
        String base = UUID.randomUUID().toString().replace("-", "");
        String ext = MinioUtil.safeExt(fileName);
        return date + "/" + base + ext;
    }

    /**
     * 获取文件扩展名
     *
     * @param fileName 文件名
     * @return 扩展名
     */
    public static String safeExt(String fileName) {
        if (fileName == null) {
            return "";
        }
        int index = fileName.lastIndexOf(".");
        if (index >= 0 && index < fileName.length() - 1) {
            return fileName.substring(index);
        }
        return "";
    }

    /**
     * 获取文件内容类型
     *
     * @param fileName 文件名
     * @return 内容类型
     */
    public static String pickContentType(String contentType, String fileName) {
        if (contentType != null && !contentType.isEmpty()) {
            return contentType;
        }
        try {
            if (fileName != null) {
                String probed = Files.probeContentType(new File(fileName).toPath());
                if (probed != null) {
                    return probed;
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return MediaType.APPLICATION_OCTET_STREAM_VALUE;
    }

}
