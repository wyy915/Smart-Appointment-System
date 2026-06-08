package com.smart.hospital.dao.clinical.pojo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 术前影像主记录实体，对应表 preop_image_record。
 */
@Data
public class PreopImageRecordPO implements Serializable {

    private Long id;

    private String imageRecordNo;

    private Long caseId;

    private Long patientId;

    private String modality;

    private String bodyPart;

    private Date acquisitionTime;

    private String sourceHospital;

    private String studyUid;

    private String seriesUid;

    private Integer status;

    private String remark;

    private Date createTime;

    private Date updateTime;

    private static final long serialVersionUID = 1L;
}
