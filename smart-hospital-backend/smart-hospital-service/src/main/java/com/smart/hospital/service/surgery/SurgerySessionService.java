package com.smart.hospital.service.surgery;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.clinical.mapper.PatientCaseMapper;
import com.smart.hospital.dao.clinical.pojo.PatientCasePO;
import com.smart.hospital.dao.hospital.mapper.DoctorMapper;
import com.smart.hospital.dao.hospital.mapper.PatientMapper;
import com.smart.hospital.dao.surgery.mapper.CalibrationRecordMapper;
import com.smart.hospital.dao.surgery.mapper.CalibrationVersionMapper;
import com.smart.hospital.dao.surgery.mapper.SurgerySessionMapper;
import com.smart.hospital.dao.surgery.mapper.SurgicalPlanMapper;
import com.smart.hospital.dao.surgery.mapper.SurgicalPlanVersionMapper;
import com.smart.hospital.dao.surgery.pojo.CalibrationRecordPO;
import com.smart.hospital.dao.surgery.pojo.CalibrationVersionPO;
import com.smart.hospital.dao.surgery.pojo.SurgerySessionPO;
import com.smart.hospital.dao.surgery.pojo.SurgicalPlanPO;
import com.smart.hospital.dao.surgery.pojo.SurgicalPlanVersionPO;
import com.smart.hospital.dao.system.mapper.SysUserMapper;
import com.smart.hospital.service.trace.AuditTraceAutoService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 手术执行会话服务。
 */
@Service
public class SurgerySessionService {

    @Autowired
    private SurgerySessionMapper surgerySessionMapper;

    @Autowired
    private PatientCaseMapper patientCaseMapper;

    @Autowired
    private PatientMapper patientMapper;

    @Autowired
    private SurgicalPlanVersionMapper surgicalPlanVersionMapper;

    @Autowired
    private SurgicalPlanMapper surgicalPlanMapper;

    @Autowired
    private CalibrationVersionMapper calibrationVersionMapper;

    @Autowired
    private CalibrationRecordMapper calibrationRecordMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private DoctorMapper doctorMapper;

    @Autowired
    private AuditTraceAutoService auditTraceAutoService;

    public SurgerySessionPO createSession(SurgerySessionPO surgerySessionPO) {
        normalizeSessionFields(surgerySessionPO);
        CheckUtil.Biz.INSTANCE
                .noNull(surgerySessionPO, "手术会话不能为空")
                .strNotBlank(surgerySessionPO.getSessionNo(), "会话编号不能为空")
                .noNull(surgerySessionPO.getCaseId(), "病例ID不能为空")
                .noNull(surgerySessionPO.getPatientId(), "患者ID不能为空");

        CheckUtil.Biz.INSTANCE.isTrue(surgerySessionMapper.selectOneBySessionNo(surgerySessionPO.getSessionNo()) == null, "会话编号已存在");
        validateSessionReferences(surgerySessionPO.getCaseId(), surgerySessionPO.getPatientId(), surgerySessionPO.getPlanVersionId(),
                surgerySessionPO.getCalibrationVersionId(), surgerySessionPO.getOperatorId(), surgerySessionPO.getSurgeonId());
        if (surgerySessionPO.getSessionType() == null) {
            surgerySessionPO.setSessionType(1);
        }
        if (surgerySessionPO.getStatus() == null) {
            surgerySessionPO.setStatus(1);
        }
        surgerySessionMapper.insertSelective(surgerySessionPO);
        SurgerySessionPO createdPO = surgerySessionMapper.selectOneBySessionNo(surgerySessionPO.getSessionNo());
        auditTraceAutoService.logCreate("SURGERY_SESSION", createdPO.getId(), null, null, "创建手术执行会话", createdPO);
        return createdPO;
    }

    public SurgerySessionPO updateSession(SurgerySessionPO surgerySessionPO) {
        normalizeSessionFields(surgerySessionPO);
        CheckUtil.Biz.INSTANCE
                .noNull(surgerySessionPO, "手术会话不能为空")
                .noNull(surgerySessionPO.getId(), "会话ID不能为空");

        SurgerySessionPO existPO = surgerySessionMapper.selectOneById(surgerySessionPO.getId());
        CheckUtil.Biz.INSTANCE.noNull(existPO, "手术会话不存在");
        if (StringUtils.isNotBlank(surgerySessionPO.getSessionNo()) && !surgerySessionPO.getSessionNo().equals(existPO.getSessionNo())) {
            CheckUtil.Biz.INSTANCE.isTrue(surgerySessionMapper.selectOneBySessionNo(surgerySessionPO.getSessionNo()) == null, "会话编号已存在");
        }
        validateSessionReferences(
                surgerySessionPO.getCaseId() == null ? existPO.getCaseId() : surgerySessionPO.getCaseId(),
                surgerySessionPO.getPatientId() == null ? existPO.getPatientId() : surgerySessionPO.getPatientId(),
                surgerySessionPO.getPlanVersionId() == null ? existPO.getPlanVersionId() : surgerySessionPO.getPlanVersionId(),
                surgerySessionPO.getCalibrationVersionId() == null ? existPO.getCalibrationVersionId() : surgerySessionPO.getCalibrationVersionId(),
                surgerySessionPO.getOperatorId() == null ? existPO.getOperatorId() : surgerySessionPO.getOperatorId(),
                surgerySessionPO.getSurgeonId() == null ? existPO.getSurgeonId() : surgerySessionPO.getSurgeonId()
        );
        SurgerySessionPO beforePO = surgerySessionMapper.selectOneById(surgerySessionPO.getId());
        surgerySessionMapper.updateSelective(surgerySessionPO);
        SurgerySessionPO afterPO = surgerySessionMapper.selectOneById(surgerySessionPO.getId());
        auditTraceAutoService.logUpdate("SURGERY_SESSION", afterPO.getId(), null, null, "更新手术执行会话", beforePO, afterPO);
        return afterPO;
    }

    public SurgerySessionPO getSessionDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "会话ID不能为空");
        SurgerySessionPO surgerySessionPO = surgerySessionMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(surgerySessionPO, "手术会话不存在");
        return surgerySessionPO;
    }

    public PageResult<SurgerySessionPO> querySessionList(Long caseId, Long patientId, Integer sessionType, Integer status,
                                                         Long operatorId, Long surgeonId, Date beginStartTime, Date endStartTime,
                                                         Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<SurgerySessionPO> result = surgerySessionMapper.search(caseId, patientId, sessionType, status,
                operatorId, surgeonId, beginStartTime, endStartTime, offset, currentPageSize);
        int total = surgerySessionMapper.searchCount(caseId, patientId, sessionType, status,
                operatorId, surgeonId, beginStartTime, endStartTime);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    private void validateSessionReferences(Long caseId, Long patientId, Long planVersionId, Long calibrationVersionId,
                                           Long operatorId, Long surgeonId) {
        PatientCasePO patientCasePO = patientCaseMapper.selectOneById(caseId);
        CheckUtil.Biz.INSTANCE
                .noNull(patientCasePO, "病例不存在")
                .noNull(patientMapper.selectOneById(patientId), "患者不存在")
                .isTrue(patientId.equals(patientCasePO.getPatientId()), "会话中的患者与病例归属不一致");

        if (planVersionId != null) {
            SurgicalPlanVersionPO surgicalPlanVersionPO = surgicalPlanVersionMapper.selectOneById(planVersionId);
            CheckUtil.Biz.INSTANCE.noNull(surgicalPlanVersionPO, "手术方案版本不存在");
            SurgicalPlanPO surgicalPlanPO = surgicalPlanMapper.selectOneById(surgicalPlanVersionPO.getPlanId());
            CheckUtil.Biz.INSTANCE
                    .noNull(surgicalPlanPO, "手术方案不存在")
                    .isTrue(caseId.equals(surgicalPlanPO.getCaseId()), "手术方案版本不属于当前病例");
        }
        if (calibrationVersionId != null) {
            CalibrationVersionPO calibrationVersionPO = calibrationVersionMapper.selectOneById(calibrationVersionId);
            CheckUtil.Biz.INSTANCE.noNull(calibrationVersionPO, "标定版本不存在");
            CalibrationRecordPO calibrationRecordPO = calibrationRecordMapper.selectOneById(calibrationVersionPO.getCalibrationRecordId());
            CheckUtil.Biz.INSTANCE
                    .noNull(calibrationRecordPO, "标定记录不存在")
                    .isTrue(caseId.equals(calibrationRecordPO.getCaseId()), "标定版本不属于当前病例");
        }
        if (operatorId != null) {
            CheckUtil.Biz.INSTANCE.noNull(sysUserMapper.selectOneById(operatorId), "操作用户不存在");
        }
        if (surgeonId != null) {
            CheckUtil.Biz.INSTANCE.noNull(doctorMapper.selectOneById(surgeonId), "手术医生不存在");
        }
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }

    private void normalizeSessionFields(SurgerySessionPO surgerySessionPO) {
        if (surgerySessionPO == null) {
            return;
        }
        surgerySessionPO.setSessionNo(trimToNull(surgerySessionPO.getSessionNo()));
        surgerySessionPO.setRemark(trimToNull(surgerySessionPO.getRemark()));
    }

    private String trimToNull(String value) {
        return StringUtils.isBlank(value) ? null : value.trim();
    }
}
