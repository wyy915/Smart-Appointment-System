package com.smart.hospital.service.surgery;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.clinical.mapper.PatientCaseMapper;
import com.smart.hospital.dao.clinical.pojo.PatientCasePO;
import com.smart.hospital.dao.hospital.mapper.PatientMapper;
import com.smart.hospital.dao.surgery.mapper.CalibrationRecordMapper;
import com.smart.hospital.dao.surgery.mapper.CalibrationVersionMapper;
import com.smart.hospital.dao.surgery.pojo.CalibrationRecordPO;
import com.smart.hospital.dao.surgery.pojo.CalibrationVersionPO;
import com.smart.hospital.dao.system.mapper.SysUserMapper;
import com.smart.hospital.service.trace.AuditTraceAutoService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 标定主记录与版本服务。
 */
@Service
public class CalibrationService {

    @Autowired
    private CalibrationRecordMapper calibrationRecordMapper;

    @Autowired
    private CalibrationVersionMapper calibrationVersionMapper;

    @Autowired
    private PatientCaseMapper patientCaseMapper;

    @Autowired
    private PatientMapper patientMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private AuditTraceAutoService auditTraceAutoService;

    public CalibrationRecordPO createCalibrationRecord(CalibrationRecordPO calibrationRecordPO) {
        normalizeCalibrationRecordFields(calibrationRecordPO);
        CheckUtil.Biz.INSTANCE
                .noNull(calibrationRecordPO, "标定记录不能为空")
                .strNotBlank(calibrationRecordPO.getCalibrationNo(), "标定编号不能为空")
                .noNull(calibrationRecordPO.getCaseId(), "病例ID不能为空")
                .noNull(calibrationRecordPO.getPatientId(), "患者ID不能为空");

        CheckUtil.Biz.INSTANCE.isTrue(calibrationRecordMapper.selectOneByCalibrationNo(calibrationRecordPO.getCalibrationNo()) == null, "标定编号已存在");
        validateCalibrationRecordReferences(calibrationRecordPO.getCaseId(), calibrationRecordPO.getPatientId(), calibrationRecordPO.getOperatorId());
        if (calibrationRecordPO.getCalibrationType() == null) {
            calibrationRecordPO.setCalibrationType(1);
        }
        if (calibrationRecordPO.getStatus() == null) {
            calibrationRecordPO.setStatus(1);
        }
        calibrationRecordMapper.insertSelective(calibrationRecordPO);
        CalibrationRecordPO createdPO = calibrationRecordMapper.selectOneByCalibrationNo(calibrationRecordPO.getCalibrationNo());
        auditTraceAutoService.logCreate("CALIBRATION_RECORD", createdPO.getId(), null, null, "创建标定主记录", createdPO);
        return createdPO;
    }

    public CalibrationRecordPO updateCalibrationRecord(CalibrationRecordPO calibrationRecordPO) {
        normalizeCalibrationRecordFields(calibrationRecordPO);
        CheckUtil.Biz.INSTANCE
                .noNull(calibrationRecordPO, "标定记录不能为空")
                .noNull(calibrationRecordPO.getId(), "标定记录ID不能为空");

        CalibrationRecordPO existPO = calibrationRecordMapper.selectOneById(calibrationRecordPO.getId());
        CheckUtil.Biz.INSTANCE.noNull(existPO, "标定记录不存在");
        if (StringUtils.isNotBlank(calibrationRecordPO.getCalibrationNo()) && !calibrationRecordPO.getCalibrationNo().equals(existPO.getCalibrationNo())) {
            CheckUtil.Biz.INSTANCE.isTrue(calibrationRecordMapper.selectOneByCalibrationNo(calibrationRecordPO.getCalibrationNo()) == null, "标定编号已存在");
        }
        validateCalibrationRecordReferences(
                calibrationRecordPO.getCaseId() == null ? existPO.getCaseId() : calibrationRecordPO.getCaseId(),
                calibrationRecordPO.getPatientId() == null ? existPO.getPatientId() : calibrationRecordPO.getPatientId(),
                calibrationRecordPO.getOperatorId() == null ? existPO.getOperatorId() : calibrationRecordPO.getOperatorId()
        );
        CalibrationRecordPO beforePO = calibrationRecordMapper.selectOneById(calibrationRecordPO.getId());
        calibrationRecordMapper.updateSelective(calibrationRecordPO);
        CalibrationRecordPO afterPO = calibrationRecordMapper.selectOneById(calibrationRecordPO.getId());
        auditTraceAutoService.logUpdate("CALIBRATION_RECORD", afterPO.getId(), null, null, "更新标定主记录", beforePO, afterPO);
        return afterPO;
    }

    public CalibrationRecordPO getCalibrationRecordDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "标定记录ID不能为空");
        CalibrationRecordPO calibrationRecordPO = calibrationRecordMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(calibrationRecordPO, "标定记录不存在");
        return calibrationRecordPO;
    }

    public PageResult<CalibrationRecordPO> queryCalibrationRecordList(Long caseId, Long patientId, Integer status,
                                                                      Integer calibrationType, Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<CalibrationRecordPO> result = calibrationRecordMapper.search(caseId, patientId, status, calibrationType, offset, currentPageSize);
        int total = calibrationRecordMapper.searchCount(caseId, patientId, status, calibrationType);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    public CalibrationVersionPO getCalibrationVersionDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "标定版本ID不能为空");
        CalibrationVersionPO calibrationVersionPO = calibrationVersionMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(calibrationVersionPO, "标定版本不存在");
        return calibrationVersionPO;
    }

    public List<CalibrationVersionPO> queryCalibrationVersionList(Long calibrationRecordId) {
        CheckUtil.Biz.INSTANCE.noNull(calibrationRecordId, "标定记录ID不能为空");
        CheckUtil.Biz.INSTANCE.noNull(calibrationRecordMapper.selectOneById(calibrationRecordId), "标定记录不存在");
        return calibrationVersionMapper.selectAllByCalibrationRecordId(calibrationRecordId);
    }

    public CalibrationVersionPO createCalibrationVersion(CalibrationVersionPO calibrationVersionPO) {
        normalizeCalibrationVersionFields(calibrationVersionPO);
        CheckUtil.Biz.INSTANCE
                .noNull(calibrationVersionPO, "标定版本不能为空")
                .noNull(calibrationVersionPO.getCalibrationRecordId(), "标定记录ID不能为空")
                .strNotBlank(calibrationVersionPO.getParameterSnapshot(), "标定参数快照不能为空");

        CalibrationRecordPO calibrationRecordPO = calibrationRecordMapper.selectOneById(calibrationVersionPO.getCalibrationRecordId());
        CheckUtil.Biz.INSTANCE.noNull(calibrationRecordPO, "标定记录不存在");
        if (calibrationVersionPO.getSourceVersionId() != null) {
            CalibrationVersionPO sourceVersionPO = calibrationVersionMapper.selectOneById(calibrationVersionPO.getSourceVersionId());
            CheckUtil.Biz.INSTANCE
                    .noNull(sourceVersionPO, "来源版本不存在")
                    .isTrue(calibrationRecordPO.getId().equals(sourceVersionPO.getCalibrationRecordId()), "来源版本不属于当前标定记录");
        }
        if (calibrationVersionPO.getCreatedBy() != null) {
            CheckUtil.Biz.INSTANCE.noNull(sysUserMapper.selectOneById(calibrationVersionPO.getCreatedBy()), "版本创建人不存在");
        }
        Integer maxVersionNo = calibrationVersionMapper.selectMaxVersionNoByRecordId(calibrationVersionPO.getCalibrationRecordId());
        calibrationVersionPO.setVersionNo((maxVersionNo == null ? 0 : maxVersionNo) + 1);
        if (calibrationVersionPO.getStatus() == null) {
            calibrationVersionPO.setStatus(1);
        }
        calibrationVersionPO.setIsCurrent(0);
        calibrationVersionMapper.insertSelective(calibrationVersionPO);
        CalibrationVersionPO createdPO = calibrationVersionMapper.selectOneByRecordIdAndVersionNo(calibrationVersionPO.getCalibrationRecordId(), calibrationVersionPO.getVersionNo());
        auditTraceAutoService.logCreate("CALIBRATION_RECORD", createdPO.getCalibrationRecordId(),
                "CALIBRATION_VERSION", createdPO.getId(), "新增标定版本", createdPO);
        return createdPO;
    }

    @Transactional(rollbackFor = Exception.class)
    public CalibrationVersionPO publishCalibrationVersion(Long versionId, Long publishedBy) {
        CheckUtil.Biz.INSTANCE.noNull(versionId, "标定版本ID不能为空");
        CalibrationVersionPO calibrationVersionPO = calibrationVersionMapper.selectOneById(versionId);
        CheckUtil.Biz.INSTANCE.noNull(calibrationVersionPO, "标定版本不存在");
        if (publishedBy != null) {
            CheckUtil.Biz.INSTANCE.noNull(sysUserMapper.selectOneById(publishedBy), "发布人不存在");
        }

        CalibrationVersionPO beforeVersionPO = calibrationVersionMapper.selectOneById(versionId);
        calibrationVersionMapper.clearCurrentByCalibrationRecordId(calibrationVersionPO.getCalibrationRecordId());

        CalibrationVersionPO updateVersionPO = new CalibrationVersionPO();
        updateVersionPO.setId(versionId);
        updateVersionPO.setIsCurrent(1);
        updateVersionPO.setStatus(2);
        updateVersionPO.setPublishedBy(publishedBy);
        updateVersionPO.setPublishedTime(new Date());
        calibrationVersionMapper.updateSelective(updateVersionPO);

        CalibrationRecordPO updateRecordPO = new CalibrationRecordPO();
        updateRecordPO.setId(calibrationVersionPO.getCalibrationRecordId());
        updateRecordPO.setCurrentVersionId(versionId);
        updateRecordPO.setStatus(2);
        calibrationRecordMapper.updateSelective(updateRecordPO);

        CalibrationRecordPO calibrationRecordPO = calibrationRecordMapper.selectOneById(calibrationVersionPO.getCalibrationRecordId());
        PatientCasePO updateCasePO = new PatientCasePO();
        updateCasePO.setId(calibrationRecordPO.getCaseId());
        updateCasePO.setCurrentCalibrationVersionId(versionId);
        patientCaseMapper.updateSelective(updateCasePO);

        CalibrationVersionPO afterVersionPO = calibrationVersionMapper.selectOneById(versionId);
        auditTraceAutoService.logPublish("CALIBRATION_RECORD", calibrationVersionPO.getCalibrationRecordId(),
                "CALIBRATION_VERSION", versionId, "发布标定版本", beforeVersionPO, afterVersionPO);
        return afterVersionPO;
    }

    private void validateCalibrationRecordReferences(Long caseId, Long patientId, Long operatorId) {
        PatientCasePO patientCasePO = patientCaseMapper.selectOneById(caseId);
        CheckUtil.Biz.INSTANCE
                .noNull(patientCasePO, "病例不存在")
                .noNull(patientMapper.selectOneById(patientId), "患者不存在")
                .isTrue(patientId.equals(patientCasePO.getPatientId()), "标定记录中的患者与病例归属不一致");
        if (operatorId != null) {
            CheckUtil.Biz.INSTANCE.noNull(sysUserMapper.selectOneById(operatorId), "操作人不存在");
        }
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }

    private void normalizeCalibrationRecordFields(CalibrationRecordPO calibrationRecordPO) {
        if (calibrationRecordPO == null) {
            return;
        }
        calibrationRecordPO.setCalibrationNo(trimToNull(calibrationRecordPO.getCalibrationNo()));
        calibrationRecordPO.setRobotDeviceCode(trimToNull(calibrationRecordPO.getRobotDeviceCode()));
        calibrationRecordPO.setRemark(trimToNull(calibrationRecordPO.getRemark()));
    }

    private void normalizeCalibrationVersionFields(CalibrationVersionPO calibrationVersionPO) {
        if (calibrationVersionPO == null) {
            return;
        }
        calibrationVersionPO.setParameterSnapshot(trimToNull(calibrationVersionPO.getParameterSnapshot()));
        calibrationVersionPO.setParameterHash(trimToNull(calibrationVersionPO.getParameterHash()));
        calibrationVersionPO.setRemark(trimToNull(calibrationVersionPO.getRemark()));
    }

    private String trimToNull(String value) {
        return StringUtils.isBlank(value) ? null : value.trim();
    }
}
