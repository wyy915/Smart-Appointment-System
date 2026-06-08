package com.smart.hospital.dao.clinical.mapper;

import com.smart.hospital.dao.clinical.pojo.PreopImageRecordPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 术前影像主记录 Mapper。
 */
public interface PreopImageRecordMapper {

    int insertSelective(PreopImageRecordPO preopImageRecordPO);

    int updateSelective(PreopImageRecordPO preopImageRecordPO);

    PreopImageRecordPO selectOneById(@Param("id") Long id);

    PreopImageRecordPO selectOneByImageRecordNo(@Param("imageRecordNo") String imageRecordNo);

    List<PreopImageRecordPO> search(@Param("caseId") Long caseId,
                                    @Param("patientId") Long patientId,
                                    @Param("modality") String modality,
                                    @Param("status") Integer status,
                                    @Param("keywords") String keywords,
                                    @Param("offset") Long offset,
                                    @Param("limit") Integer limit);

    int searchCount(@Param("caseId") Long caseId,
                    @Param("patientId") Long patientId,
                    @Param("modality") String modality,
                    @Param("status") Integer status,
                    @Param("keywords") String keywords);
}
