package com.smart.hospital.dao.clinical.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 术前影像文件实体，对应表 preop_image_file。
 */
@Data
public class PreopImageFilePO implements Serializable {

    private Long id;

    private Long imageRecordId;

    private String fileName;

    private String fileType;

    private String storageUri;

    private String storageBucket;

    private Long fileSize;

    private String sha256;

    private String mimeType;

    private Integer sliceCount;

    private Long uploadedBy;

    private Date createTime;

    private static final long serialVersionUID = 1L;
}
