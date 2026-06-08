package com.smart.hospital.dao.trace.mapper;

import com.smart.hospital.dao.trace.pojo.AttachmentManifestPO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 通用附件登记 Mapper。
 */
public interface AttachmentManifestMapper {

    int insertSelective(AttachmentManifestPO attachmentManifestPO);

    AttachmentManifestPO selectOneById(@Param("id") Long id);

    List<AttachmentManifestPO> search(@Param("businessType") String businessType,
                                      @Param("businessId") Long businessId,
                                      @Param("versionType") String versionType,
                                      @Param("versionId") Long versionId,
                                      @Param("fileType") String fileType,
                                      @Param("uploadedBy") Long uploadedBy,
                                      @Param("offset") Long offset,
                                      @Param("limit") Integer limit);

    int searchCount(@Param("businessType") String businessType,
                    @Param("businessId") Long businessId,
                    @Param("versionType") String versionType,
                    @Param("versionId") Long versionId,
                    @Param("fileType") String fileType,
                    @Param("uploadedBy") Long uploadedBy);
}
