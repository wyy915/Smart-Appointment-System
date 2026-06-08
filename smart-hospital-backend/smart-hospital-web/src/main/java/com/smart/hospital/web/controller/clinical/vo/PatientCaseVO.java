package com.smart.hospital.web.controller.clinical.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("病例展示对象")
public class PatientCaseVO {

    @ApiModelProperty("病例ID")
    private Long id;

    @ApiModelProperty("病例编号")
    private String caseNo;

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("科室ID")
    private Long departmentId;

    @ApiModelProperty("主治医生ID")
    private Long attendingDoctorId;

    @ApiModelProperty("责任工程师用户ID")
    private Long responsibleEngineerId;

    @ApiModelProperty("病例类型")
    private Integer caseType;

    @ApiModelProperty("主诉")
    private String chiefComplaint;

    @ApiModelProperty("初步诊断")
    private String preliminaryDiagnosis;

    @ApiModelProperty("拟实施手术名称")
    private String plannedSurgeryName;

    @ApiModelProperty("病例状态")
    private Integer caseStatus;

    @ApiModelProperty("当前方案版本ID")
    private Long currentPlanVersionId;

    @ApiModelProperty("当前标定版本ID")
    private Long currentCalibrationVersionId;

    @ApiModelProperty("计划手术时间")
    private Date plannedSurgeryTime;

    @ApiModelProperty("实际手术时间")
    private Date actualSurgeryTime;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("更新时间")
    private Date updateTime;
}
