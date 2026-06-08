package com.smart.hospital.dao.trace.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 通用附件登记实体，对应表 attachment_manifest。
 */
@Data
public class AttachmentManifestPO implements Serializable {

    private Long id;

    private String businessType;

    private Long businessId;

    private String versionType;

    private Long versionId;

    private String fileName;

    private String fileType;

    private String storageUri;

    private String storageBucket;

    private String sha256;

    private Long fileSize;

    private Long uploadedBy;

    private Integer visibility;

    private Date createTime;

    private static final long serialVersionUID = 1L;
}
