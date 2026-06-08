package com.smart.hospital.dao.surgery.mapper;

import com.smart.hospital.dao.surgery.pojo.CalibrationRecordPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 标定主记录 Mapper。
 */
public interface CalibrationRecordMapper {

    int insertSelective(CalibrationRecordPO calibrationRecordPO);

    int updateSelective(CalibrationRecordPO calibrationRecordPO);

    CalibrationRecordPO selectOneById(@Param("id") Long id);

    CalibrationRecordPO selectOneByCalibrationNo(@Param("calibrationNo") String calibrationNo);

    List<CalibrationRecordPO> search(@Param("caseId") Long caseId,
                                     @Param("patientId") Long patientId,
                                     @Param("status") Integer status,
                                     @Param("calibrationType") Integer calibrationType,
                                     @Param("offset") Long offset,
                                     @Param("limit") Integer limit);

    int searchCount(@Param("caseId") Long caseId,
                    @Param("patientId") Long patientId,
                    @Param("status") Integer status,
                    @Param("calibrationType") Integer calibrationType);
}
