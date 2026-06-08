package com.smart.hospital.dao.clinical.mapper;

import com.smart.hospital.dao.clinical.pojo.PreopImageFilePO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 术前影像文件 Mapper。
 */
public interface PreopImageFileMapper {

    int insertSelective(PreopImageFilePO preopImageFilePO);

    int updateSelective(PreopImageFilePO preopImageFilePO);

    PreopImageFilePO selectOneById(@Param("id") Long id);

    List<PreopImageFilePO> selectAllByImageRecordId(@Param("imageRecordId") Long imageRecordId);
}
