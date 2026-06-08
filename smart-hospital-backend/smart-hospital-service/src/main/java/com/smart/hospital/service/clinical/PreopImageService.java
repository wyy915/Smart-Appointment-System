package com.smart.hospital.service.clinical;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.clinical.mapper.PreopImageFileMapper;
import com.smart.hospital.dao.clinical.mapper.PreopImageRecordMapper;
import com.smart.hospital.dao.clinical.pojo.PatientCasePO;
import com.smart.hospital.dao.clinical.pojo.PreopImageFilePO;
import com.smart.hospital.dao.clinical.pojo.PreopImageRecordPO;
import com.smart.hospital.dao.hospital.mapper.PatientMapper;
import com.smart.hospital.dao.system.mapper.SysUserMapper;
import com.smart.hospital.dao.trace.pojo.AttachmentManifestPO;
import com.smart.hospital.service.trace.AttachmentManifestService;
import com.smart.hospital.service.trace.AuditTraceAutoService;
import com.smart.hospital.service.trace.LocalFileStorageService;
import com.smart.hospital.service.trace.StoredFileInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 术前影像主记录与文件服务。
 */
@Service
public class PreopImageService {

    @Autowired
    private PreopImageRecordMapper preopImageRecordMapper;

    @Autowired
    private PreopImageFileMapper preopImageFileMapper;

    @Autowired
    private PatientCaseService patientCaseService;

    @Autowired
    private PatientMapper patientMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private AttachmentManifestService attachmentManifestService;

    @Autowired
    private AuditTraceAutoService auditTraceAutoService;

    @Autowired
    private LocalFileStorageService localFileStorageService;

    public PreopImageRecordPO createImageRecord(PreopImageRecordPO preopImageRecordPO) {
        normalizeImageRecordFields(preopImageRecordPO);
        CheckUtil.Biz.INSTANCE
                .noNull(preopImageRecordPO, "术前影像记录不能为空")
                .strNotBlank(preopImageRecordPO.getImageRecordNo(), "影像记录编号不能为空")
                .noNull(preopImageRecordPO.getCaseId(), "病例ID不能为空")
                .noNull(preopImageRecordPO.getPatientId(), "患者ID不能为空")
                .strNotBlank(preopImageRecordPO.getModality(), "影像类型不能为空");

        CheckUtil.Biz.INSTANCE.isTrue(preopImageRecordMapper.selectOneByImageRecordNo(preopImageRecordPO.getImageRecordNo()) == null, "影像记录编号已存在");
        validateCasePatientRelation(preopImageRecordPO.getCaseId(), preopImageRecordPO.getPatientId());
        if (preopImageRecordPO.getStatus() == null) {
            preopImageRecordPO.setStatus(1);
        }
        preopImageRecordMapper.insertSelective(preopImageRecordPO);
        PreopImageRecordPO createdPO = preopImageRecordMapper.selectOneByImageRecordNo(preopImageRecordPO.getImageRecordNo());
        auditTraceAutoService.logCreate("PREOP_IMAGE_RECORD", createdPO.getId(), null, null, "创建术前影像记录", createdPO);
        return createdPO;
    }

    public PreopImageRecordPO updateImageRecord(PreopImageRecordPO preopImageRecordPO) {
        normalizeImageRecordFields(preopImageRecordPO);
        CheckUtil.Biz.INSTANCE
                .noNull(preopImageRecordPO, "术前影像记录不能为空")
                .noNull(preopImageRecordPO.getId(), "影像记录ID不能为空");

        PreopImageRecordPO existPO = preopImageRecordMapper.selectOneById(preopImageRecordPO.getId());
        CheckUtil.Biz.INSTANCE.noNull(existPO, "术前影像记录不存在");
        if (StringUtils.isNotBlank(preopImageRecordPO.getImageRecordNo()) && !preopImageRecordPO.getImageRecordNo().equals(existPO.getImageRecordNo())) {
            CheckUtil.Biz.INSTANCE.isTrue(preopImageRecordMapper.selectOneByImageRecordNo(preopImageRecordPO.getImageRecordNo()) == null, "影像记录编号已存在");
        }
        validateCasePatientRelation(
                preopImageRecordPO.getCaseId() == null ? existPO.getCaseId() : preopImageRecordPO.getCaseId(),
                preopImageRecordPO.getPatientId() == null ? existPO.getPatientId() : preopImageRecordPO.getPatientId()
        );
        PreopImageRecordPO beforePO = preopImageRecordMapper.selectOneById(preopImageRecordPO.getId());
        preopImageRecordMapper.updateSelective(preopImageRecordPO);
        PreopImageRecordPO afterPO = preopImageRecordMapper.selectOneById(preopImageRecordPO.getId());
        auditTraceAutoService.logUpdate("PREOP_IMAGE_RECORD", afterPO.getId(), null, null, "更新术前影像记录", beforePO, afterPO);
        return afterPO;
    }

    public PreopImageRecordPO getImageRecordDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "影像记录ID不能为空");
        PreopImageRecordPO preopImageRecordPO = preopImageRecordMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(preopImageRecordPO, "术前影像记录不存在");
        return preopImageRecordPO;
    }

    public PageResult<PreopImageRecordPO> queryImageRecordList(Long caseId, Long patientId, String modality,
                                                               Integer status, String keywords,
                                                               Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<PreopImageRecordPO> result = preopImageRecordMapper.search(caseId, patientId, modality, status, keywords, offset, currentPageSize);
        int total = preopImageRecordMapper.searchCount(caseId, patientId, modality, status, keywords);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    public PreopImageFilePO createImageFile(PreopImageFilePO preopImageFilePO) {
        normalizeImageFileFields(preopImageFilePO);
        CheckUtil.Biz.INSTANCE
                .noNull(preopImageFilePO, "术前影像文件不能为空")
                .noNull(preopImageFilePO.getImageRecordId(), "影像记录ID不能为空")
                .strNotBlank(preopImageFilePO.getFileName(), "文件名不能为空")
                .strNotBlank(preopImageFilePO.getFileType(), "文件类型不能为空")
                .strNotBlank(preopImageFilePO.getStorageUri(), "存储路径不能为空");

        CheckUtil.Biz.INSTANCE.noNull(preopImageRecordMapper.selectOneById(preopImageFilePO.getImageRecordId()), "影像记录不存在");
        if (preopImageFilePO.getUploadedBy() != null) {
            CheckUtil.Biz.INSTANCE.noNull(sysUserMapper.selectOneById(preopImageFilePO.getUploadedBy()), "上传人不存在");
        }
        preopImageFileMapper.insertSelective(preopImageFilePO);
        auditTraceAutoService.logCreate("PREOP_IMAGE_RECORD", preopImageFilePO.getImageRecordId(),
                "PREOP_IMAGE_FILE", preopImageFilePO.getId(), "新增术前影像文件元数据", preopImageFilePO);
        return preopImageFilePO;
    }

    public PreopImageFilePO uploadImageFile(MultipartFile file, PreopImageFilePO requestPO) {
        StoredFileInfo storedFileInfo = localFileStorageService.store(file, "preop-image");
        requestPO.setFileName(storedFileInfo.getOriginalFileName());
        requestPO.setStorageUri(storedFileInfo.getStorageUri());
        requestPO.setStorageBucket(storedFileInfo.getStorageBucket());
        requestPO.setFileSize(storedFileInfo.getFileSize());
        requestPO.setSha256(storedFileInfo.getSha256());
        requestPO.setMimeType(storedFileInfo.getMimeType());
        PreopImageFilePO createdPO = createImageFile(requestPO);

        AttachmentManifestPO attachmentManifestPO = new AttachmentManifestPO();
        attachmentManifestPO.setBusinessType("PREOP_IMAGE_RECORD");
        attachmentManifestPO.setBusinessId(createdPO.getImageRecordId());
        attachmentManifestPO.setVersionType("PREOP_IMAGE_FILE");
        attachmentManifestPO.setVersionId(createdPO.getId());
        attachmentManifestPO.setFileName(createdPO.getFileName());
        attachmentManifestPO.setFileType(createdPO.getFileType());
        attachmentManifestPO.setStorageUri(createdPO.getStorageUri());
        attachmentManifestPO.setStorageBucket(createdPO.getStorageBucket());
        attachmentManifestPO.setSha256(createdPO.getSha256());
        attachmentManifestPO.setFileSize(createdPO.getFileSize());
        attachmentManifestPO.setUploadedBy(createdPO.getUploadedBy());
        attachmentManifestPO.setVisibility(1);
        attachmentManifestService.createAttachment(attachmentManifestPO);

        return createdPO;
    }

    public PreopImageFilePO getImageFileDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "影像文件ID不能为空");
        PreopImageFilePO preopImageFilePO = preopImageFileMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(preopImageFilePO, "影像文件不存在");
        return preopImageFilePO;
    }

    public List<PreopImageFilePO> queryImageFileList(Long imageRecordId) {
        CheckUtil.Biz.INSTANCE.noNull(imageRecordId, "影像记录ID不能为空");
        CheckUtil.Biz.INSTANCE.noNull(preopImageRecordMapper.selectOneById(imageRecordId), "影像记录不存在");
        return preopImageFileMapper.selectAllByImageRecordId(imageRecordId);
    }

    private void validateCasePatientRelation(Long caseId, Long patientId) {
        PatientCasePO patientCasePO = patientCaseService.getCaseDetail(caseId);
        CheckUtil.Biz.INSTANCE
                .noNull(patientMapper.selectOneById(patientId), "患者不存在")
                .isTrue(patientId.equals(patientCasePO.getPatientId()), "影像记录中的患者与病例归属不一致");
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }

    private void normalizeImageRecordFields(PreopImageRecordPO preopImageRecordPO) {
        if (preopImageRecordPO == null) {
            return;
        }
        preopImageRecordPO.setImageRecordNo(trimToNull(preopImageRecordPO.getImageRecordNo()));
        preopImageRecordPO.setModality(trimToNull(preopImageRecordPO.getModality()));
        preopImageRecordPO.setBodyPart(trimToNull(preopImageRecordPO.getBodyPart()));
        preopImageRecordPO.setSourceHospital(trimToNull(preopImageRecordPO.getSourceHospital()));
        preopImageRecordPO.setStudyUid(trimToNull(preopImageRecordPO.getStudyUid()));
        preopImageRecordPO.setSeriesUid(trimToNull(preopImageRecordPO.getSeriesUid()));
        preopImageRecordPO.setRemark(trimToNull(preopImageRecordPO.getRemark()));
    }

    private void normalizeImageFileFields(PreopImageFilePO preopImageFilePO) {
        if (preopImageFilePO == null) {
            return;
        }
        preopImageFilePO.setFileName(trimToNull(preopImageFilePO.getFileName()));
        preopImageFilePO.setFileType(trimToNull(preopImageFilePO.getFileType()));
        preopImageFilePO.setStorageUri(trimToNull(preopImageFilePO.getStorageUri()));
        preopImageFilePO.setStorageBucket(trimToNull(preopImageFilePO.getStorageBucket()));
        preopImageFilePO.setSha256(trimToNull(preopImageFilePO.getSha256()));
        preopImageFilePO.setMimeType(trimToNull(preopImageFilePO.getMimeType()));
    }

    private String trimToNull(String value) {
        return StringUtils.isBlank(value) ? null : value.trim();
    }
}
