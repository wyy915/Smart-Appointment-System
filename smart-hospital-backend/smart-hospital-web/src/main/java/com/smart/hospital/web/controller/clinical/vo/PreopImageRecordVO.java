package com.smart.hospital.web.controller.clinical.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("术前影像记录展示对象")
public class PreopImageRecordVO {

    @ApiModelProperty("影像记录ID")
    private Long id;

    @ApiModelProperty("影像记录编号")
    private String imageRecordNo;

    @ApiModelProperty("病例ID")
    private Long caseId;

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("影像类型")
    private String modality;

    @ApiModelProperty("影像部位")
    private String bodyPart;

    @ApiModelProperty("采集时间")
    private Date acquisitionTime;

    @ApiModelProperty("来源医院")
    private String sourceHospital;

    @ApiModelProperty("Study UID")
    private String studyUid;

    @ApiModelProperty("Series UID")
    private String seriesUid;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("更新时间")
    private Date updateTime;
}
