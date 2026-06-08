package com.smart.hospital.web.controller.trace.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("附件列表查询入参")
public class AttachmentManifestQueryReqVO {

    @ApiModelProperty("业务类型")
    private String businessType;

    @ApiModelProperty("业务ID")
    private Long businessId;

    @ApiModelProperty("版本类型")
    private String versionType;

    @ApiModelProperty("版本ID")
    private Long versionId;

    @ApiModelProperty("文件类型")
    private String fileType;

    @ApiModelProperty("上传人用户ID")
    private Long uploadedBy;

    @ApiModelProperty("页码")
    private Integer pageNo;

    @ApiModelProperty("分页大小")
    private Integer pageSize;
}
