package com.smart.hospital.dao.surgery.mapper;

import com.smart.hospital.dao.surgery.pojo.CalibrationVersionPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 标定版本 Mapper。
 */
public interface CalibrationVersionMapper {

    int insertSelective(CalibrationVersionPO calibrationVersionPO);

    int updateSelective(CalibrationVersionPO calibrationVersionPO);

    int clearCurrentByCalibrationRecordId(@Param("calibrationRecordId") Long calibrationRecordId);

    CalibrationVersionPO selectOneById(@Param("id") Long id);

    CalibrationVersionPO selectOneByRecordIdAndVersionNo(@Param("calibrationRecordId") Long calibrationRecordId,
                                                         @Param("versionNo") Integer versionNo);

    Integer selectMaxVersionNoByRecordId(@Param("calibrationRecordId") Long calibrationRecordId);

    List<CalibrationVersionPO> selectAllByCalibrationRecordId(@Param("calibrationRecordId") Long calibrationRecordId);
}
