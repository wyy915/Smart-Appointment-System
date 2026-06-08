package com.smart.hospital.service.trace;

import lombok.Data;

/**
 * 本地文件存储结果。
 */
@Data
public class StoredFileInfo {

    private String originalFileName;

    private String storedFileName;

    private String storageUri;

    private String storageBucket;

    private Long fileSize;

    private String sha256;

    private String mimeType;
}
