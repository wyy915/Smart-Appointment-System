package com.smart.hospital.web.controller.trace.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("附件展示对象")
public class AttachmentManifestVO {

    @ApiModelProperty("附件ID")
    private Long id;

    @ApiModelProperty("业务类型")
    private String businessType;

    @ApiModelProperty("业务ID")
    private Long businessId;

    @ApiModelProperty("版本类型")
    private String versionType;

    @ApiModelProperty("版本ID")
    private Long versionId;

    @ApiModelProperty("文件名")
    private String fileName;

    @ApiModelProperty("文件类型")
    private String fileType;

    @ApiModelProperty("存储路径")
    private String storageUri;

    @ApiModelProperty("存储桶/根目录")
    private String storageBucket;

    @ApiModelProperty("文件哈希")
    private String sha256;

    @ApiModelProperty("文件大小")
    private Long fileSize;

    @ApiModelProperty("上传人用户ID")
    private Long uploadedBy;

    @ApiModelProperty("可见性")
    private Integer visibility;

    @ApiModelProperty("创建时间")
    private Date createTime;
}
