package com.smart.hospital.service.trace;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.system.mapper.SysUserMapper;
import com.smart.hospital.dao.trace.mapper.AttachmentManifestMapper;
import com.smart.hospital.dao.trace.pojo.AttachmentManifestPO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 通用附件登记服务。
 */
@Service
public class AttachmentManifestService {

    @Autowired
    private AttachmentManifestMapper attachmentManifestMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private AuditTraceAutoService auditTraceAutoService;

    @Autowired
    private LocalFileStorageService localFileStorageService;

    public AttachmentManifestPO createAttachment(AttachmentManifestPO attachmentManifestPO) {
        normalizeAttachmentFields(attachmentManifestPO);
        CheckUtil.Biz.INSTANCE
                .noNull(attachmentManifestPO, "附件登记信息不能为空")
                .strNotBlank(attachmentManifestPO.getBusinessType(), "业务类型不能为空")
                .noNull(attachmentManifestPO.getBusinessId(), "业务ID不能为空")
                .strNotBlank(attachmentManifestPO.getFileName(), "文件名不能为空")
                .strNotBlank(attachmentManifestPO.getFileType(), "文件类型不能为空")
                .strNotBlank(attachmentManifestPO.getStorageUri(), "存储路径不能为空");

        if (attachmentManifestPO.getUploadedBy() != null) {
            CheckUtil.Biz.INSTANCE.noNull(sysUserMapper.selectOneById(attachmentManifestPO.getUploadedBy()), "上传人不存在");
        }
        if (attachmentManifestPO.getVisibility() == null) {
            attachmentManifestPO.setVisibility(1);
        }
        attachmentManifestMapper.insertSelective(attachmentManifestPO);
        auditTraceAutoService.logCreate(attachmentManifestPO.getBusinessType(), attachmentManifestPO.getBusinessId(),
                attachmentManifestPO.getVersionType(), attachmentManifestPO.getVersionId(), "新增附件登记", attachmentManifestPO);
        return attachmentManifestPO;
    }

    public AttachmentManifestPO uploadAttachment(MultipartFile file, AttachmentManifestPO requestPO) {
        StoredFileInfo storedFileInfo = localFileStorageService.store(file, "attachment");
        requestPO.setFileName(storedFileInfo.getOriginalFileName());
        requestPO.setStorageUri(storedFileInfo.getStorageUri());
        requestPO.setStorageBucket(storedFileInfo.getStorageBucket());
        requestPO.setFileSize(storedFileInfo.getFileSize());
        requestPO.setSha256(storedFileInfo.getSha256());
        return createAttachment(requestPO);
    }

    public AttachmentManifestPO getAttachmentDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "附件ID不能为空");
        AttachmentManifestPO attachmentManifestPO = attachmentManifestMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(attachmentManifestPO, "附件不存在");
        return attachmentManifestPO;
    }

    public PageResult<AttachmentManifestPO> queryAttachmentList(String businessType, Long businessId, String versionType,
                                                               Long versionId, String fileType, Long uploadedBy,
                                                               Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<AttachmentManifestPO> result = attachmentManifestMapper.search(businessType, businessId, versionType, versionId,
                fileType, uploadedBy, offset, currentPageSize);
        int total = attachmentManifestMapper.searchCount(businessType, businessId, versionType, versionId, fileType, uploadedBy);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }

    private void normalizeAttachmentFields(AttachmentManifestPO attachmentManifestPO) {
        if (attachmentManifestPO == null) {
            return;
        }
        attachmentManifestPO.setBusinessType(trimToNull(attachmentManifestPO.getBusinessType()));
        attachmentManifestPO.setVersionType(trimToNull(attachmentManifestPO.getVersionType()));
        attachmentManifestPO.setFileName(trimToNull(attachmentManifestPO.getFileName()));
        attachmentManifestPO.setFileType(trimToNull(attachmentManifestPO.getFileType()));
        attachmentManifestPO.setStorageUri(trimToNull(attachmentManifestPO.getStorageUri()));
        attachmentManifestPO.setStorageBucket(trimToNull(attachmentManifestPO.getStorageBucket()));
        attachmentManifestPO.setSha256(trimToNull(attachmentManifestPO.getSha256()));
    }

    private String trimToNull(String value) {
        return StringUtils.isBlank(value) ? null : value.trim();
    }
}
