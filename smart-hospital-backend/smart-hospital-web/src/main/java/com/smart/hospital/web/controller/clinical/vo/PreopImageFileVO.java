package com.smart.hospital.web.controller.clinical.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("术前影像文件展示对象")
public class PreopImageFileVO {

    @ApiModelProperty("影像文件ID")
    private Long id;

    @ApiModelProperty("影像记录ID")
    private Long imageRecordId;

    @ApiModelProperty("文件名")
    private String fileName;

    @ApiModelProperty("文件类型")
    private String fileType;

    @ApiModelProperty("存储路径")
    private String storageUri;

    @ApiModelProperty("存储桶/根目录")
    private String storageBucket;

    @ApiModelProperty("文件大小")
    private Long fileSize;

    @ApiModelProperty("文件哈希")
    private String sha256;

    @ApiModelProperty("MIME 类型")
    private String mimeType;

    @ApiModelProperty("切片数量")
    private Integer sliceCount;

    @ApiModelProperty("上传人用户ID")
    private Long uploadedBy;

    @ApiModelProperty("创建时间")
    private Date createTime;
}
