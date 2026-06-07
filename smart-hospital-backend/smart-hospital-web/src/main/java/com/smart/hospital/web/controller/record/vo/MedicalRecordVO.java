package com.smart.hospital.web.controller.record.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel("病历展示对象")
public class MedicalRecordVO {

    @ApiModelProperty("病历ID")
    private Long id;

    @ApiModelProperty("病历编号")
    private String recordNo;

    @ApiModelProperty("预约ID")
    private Long appointmentId;

    @ApiModelProperty("患者ID")
    private Long patientId;

    @ApiModelProperty("医生ID")
    private Long doctorId;

    @ApiModelProperty("科室ID")
    private Long departmentId;

    @ApiModelProperty("主诉")
    private String chiefComplaint;

    @ApiModelProperty("现病史")
    private String presentIllness;

    @ApiModelProperty("既往史")
    private String pastHistory;

    @ApiModelProperty("过敏史")
    private String allergyHistory;

    @ApiModelProperty("体格检查")
    private String physicalExam;

    @ApiModelProperty("初步诊断")
    private String preliminaryDiagnosis;

    @ApiModelProperty("处理建议")
    private String treatmentAdvice;

    @ApiModelProperty("就诊时间")
    private Date visitTime;

    @ApiModelProperty("状态")
    private Integer status;
}
