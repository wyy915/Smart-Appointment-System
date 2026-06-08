package com.smart.hospital.service.clinical;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.clinical.mapper.PatientCaseMapper;
import com.smart.hospital.dao.clinical.pojo.PatientCasePO;
import com.smart.hospital.dao.hospital.mapper.DepartmentMapper;
import com.smart.hospital.dao.hospital.mapper.DoctorMapper;
import com.smart.hospital.dao.hospital.mapper.PatientMapper;
import com.smart.hospital.dao.hospital.pojo.PatientPO;
import com.smart.hospital.dao.system.mapper.SysUserMapper;
import com.smart.hospital.service.trace.AuditTraceAutoService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 患者病例主线服务。
 */
@Service
public class PatientCaseService {

    @Autowired
    private PatientCaseMapper patientCaseMapper;

    @Autowired
    private PatientMapper patientMapper;

    @Autowired
    private DepartmentMapper departmentMapper;

    @Autowired
    private DoctorMapper doctorMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private AuditTraceAutoService auditTraceAutoService;

    public PatientCasePO createCase(PatientCasePO patientCasePO) {
        normalizeCaseFields(patientCasePO);
        CheckUtil.Biz.INSTANCE
                .noNull(patientCasePO, "病例信息不能为空")
                .strNotBlank(patientCasePO.getCaseNo(), "病例编号不能为空")
                .noNull(patientCasePO.getPatientId(), "患者ID不能为空");

        CheckUtil.Biz.INSTANCE.isTrue(patientCaseMapper.selectOneByCaseNo(patientCasePO.getCaseNo()) == null, "病例编号已存在");
        validateCaseReferences(patientCasePO.getPatientId(), patientCasePO.getDepartmentId(),
                patientCasePO.getAttendingDoctorId(), patientCasePO.getResponsibleEngineerId());
        if (patientCasePO.getCaseType() == null) {
            patientCasePO.setCaseType(1);
        }
        if (patientCasePO.getCaseStatus() == null) {
            patientCasePO.setCaseStatus(1);
        }
        patientCaseMapper.insertSelective(patientCasePO);
        PatientCasePO createdPO = patientCaseMapper.selectOneByCaseNo(patientCasePO.getCaseNo());
        auditTraceAutoService.logCreate("PATIENT_CASE", createdPO.getId(), null, null, "创建病例主线", createdPO);
        return createdPO;
    }

    public PatientCasePO updateCase(PatientCasePO patientCasePO) {
        normalizeCaseFields(patientCasePO);
        CheckUtil.Biz.INSTANCE
                .noNull(patientCasePO, "病例信息不能为空")
                .noNull(patientCasePO.getId(), "病例ID不能为空");

        PatientCasePO existPO = patientCaseMapper.selectOneById(patientCasePO.getId());
        CheckUtil.Biz.INSTANCE.noNull(existPO, "病例不存在");

        if (StringUtils.isNotBlank(patientCasePO.getCaseNo()) && !patientCasePO.getCaseNo().equals(existPO.getCaseNo())) {
            CheckUtil.Biz.INSTANCE.isTrue(patientCaseMapper.selectOneByCaseNo(patientCasePO.getCaseNo()) == null, "病例编号已存在");
        }
        validateCaseReferences(
                patientCasePO.getPatientId() == null ? existPO.getPatientId() : patientCasePO.getPatientId(),
                patientCasePO.getDepartmentId() == null ? existPO.getDepartmentId() : patientCasePO.getDepartmentId(),
                patientCasePO.getAttendingDoctorId() == null ? existPO.getAttendingDoctorId() : patientCasePO.getAttendingDoctorId(),
                patientCasePO.getResponsibleEngineerId() == null ? existPO.getResponsibleEngineerId() : patientCasePO.getResponsibleEngineerId()
        );
        PatientCasePO beforePO = patientCaseMapper.selectOneById(patientCasePO.getId());
        patientCaseMapper.updateSelective(patientCasePO);
        PatientCasePO afterPO = patientCaseMapper.selectOneById(patientCasePO.getId());
        auditTraceAutoService.logUpdate("PATIENT_CASE", afterPO.getId(), null, null, "更新病例主线", beforePO, afterPO);
        return afterPO;
    }

    public PatientCasePO getCaseDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "病例ID不能为空");
        PatientCasePO patientCasePO = patientCaseMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(patientCasePO, "病例不存在");
        return patientCasePO;
    }

    public PageResult<PatientCasePO> queryCaseList(Long patientId, Long departmentId, Long attendingDoctorId,
                                                   Long responsibleEngineerId, Integer caseStatus,
                                                   String keywords, Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<PatientCasePO> result = patientCaseMapper.search(patientId, departmentId, attendingDoctorId,
                responsibleEngineerId, caseStatus, keywords, offset, currentPageSize);
        int total = patientCaseMapper.searchCount(patientId, departmentId, attendingDoctorId,
                responsibleEngineerId, caseStatus, keywords);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    private void validateCaseReferences(Long patientId, Long departmentId, Long attendingDoctorId, Long responsibleEngineerId) {
        PatientPO patientPO = patientMapper.selectOneById(patientId);
        CheckUtil.Biz.INSTANCE.noNull(patientPO, "患者不存在");
        if (departmentId != null) {
            CheckUtil.Biz.INSTANCE.noNull(departmentMapper.selectOneById(departmentId), "科室不存在");
        }
        if (attendingDoctorId != null) {
            CheckUtil.Biz.INSTANCE.noNull(doctorMapper.selectOneById(attendingDoctorId), "医生不存在");
        }
        if (responsibleEngineerId != null) {
            CheckUtil.Biz.INSTANCE.noNull(sysUserMapper.selectOneById(responsibleEngineerId), "责任工程师不存在");
        }
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }

    private void normalizeCaseFields(PatientCasePO patientCasePO) {
        if (patientCasePO == null) {
            return;
        }
        patientCasePO.setCaseNo(trimToNull(patientCasePO.getCaseNo()));
        patientCasePO.setChiefComplaint(trimToNull(patientCasePO.getChiefComplaint()));
        patientCasePO.setPreliminaryDiagnosis(trimToNull(patientCasePO.getPreliminaryDiagnosis()));
        patientCasePO.setPlannedSurgeryName(trimToNull(patientCasePO.getPlannedSurgeryName()));
        patientCasePO.setRemark(trimToNull(patientCasePO.getRemark()));
    }

    private String trimToNull(String value) {
        return StringUtils.isBlank(value) ? null : value.trim();
    }
}
