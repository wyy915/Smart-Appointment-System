package com.smart.hospital.service.surgery;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.clinical.mapper.PatientCaseMapper;
import com.smart.hospital.dao.clinical.pojo.PatientCasePO;
import com.smart.hospital.dao.hospital.mapper.PatientMapper;
import com.smart.hospital.dao.surgery.mapper.SurgicalPlanMapper;
import com.smart.hospital.dao.surgery.mapper.SurgicalPlanVersionMapper;
import com.smart.hospital.dao.surgery.pojo.SurgicalPlanPO;
import com.smart.hospital.dao.surgery.pojo.SurgicalPlanVersionPO;
import com.smart.hospital.dao.system.mapper.SysUserMapper;
import com.smart.hospital.service.trace.AuditTraceAutoService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 手术方案主记录与版本服务。
 */
@Service
public class SurgicalPlanService {

    @Autowired
    private SurgicalPlanMapper surgicalPlanMapper;

    @Autowired
    private SurgicalPlanVersionMapper surgicalPlanVersionMapper;

    @Autowired
    private PatientCaseMapper patientCaseMapper;

    @Autowired
    private PatientMapper patientMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private AuditTraceAutoService auditTraceAutoService;

    public SurgicalPlanPO createSurgicalPlan(SurgicalPlanPO surgicalPlanPO) {
        normalizeSurgicalPlanFields(surgicalPlanPO);
        CheckUtil.Biz.INSTANCE
                .noNull(surgicalPlanPO, "手术方案不能为空")
                .strNotBlank(surgicalPlanPO.getPlanNo(), "方案编号不能为空")
                .noNull(surgicalPlanPO.getCaseId(), "病例ID不能为空")
                .noNull(surgicalPlanPO.getPatientId(), "患者ID不能为空")
                .strNotBlank(surgicalPlanPO.getPlanName(), "方案名称不能为空");

        CheckUtil.Biz.INSTANCE.isTrue(surgicalPlanMapper.selectOneByPlanNo(surgicalPlanPO.getPlanNo()) == null, "方案编号已存在");
        validateSurgicalPlanReferences(surgicalPlanPO.getCaseId(), surgicalPlanPO.getPatientId(), surgicalPlanPO.getOwnerUserId());
        if (surgicalPlanPO.getPlanType() == null) {
            surgicalPlanPO.setPlanType(1);
        }
        if (surgicalPlanPO.getStatus() == null) {
            surgicalPlanPO.setStatus(1);
        }
        surgicalPlanMapper.insertSelective(surgicalPlanPO);
        SurgicalPlanPO createdPO = surgicalPlanMapper.selectOneByPlanNo(surgicalPlanPO.getPlanNo());
        auditTraceAutoService.logCreate("SURGICAL_PLAN", createdPO.getId(), null, null, "创建手术方案主记录", createdPO);
        return createdPO;
    }

    public SurgicalPlanPO updateSurgicalPlan(SurgicalPlanPO surgicalPlanPO) {
        normalizeSurgicalPlanFields(surgicalPlanPO);
        CheckUtil.Biz.INSTANCE
                .noNull(surgicalPlanPO, "手术方案不能为空")
                .noNull(surgicalPlanPO.getId(), "方案ID不能为空");

        SurgicalPlanPO existPO = surgicalPlanMapper.selectOneById(surgicalPlanPO.getId());
        CheckUtil.Biz.INSTANCE.noNull(existPO, "手术方案不存在");
        if (StringUtils.isNotBlank(surgicalPlanPO.getPlanNo()) && !surgicalPlanPO.getPlanNo().equals(existPO.getPlanNo())) {
            CheckUtil.Biz.INSTANCE.isTrue(surgicalPlanMapper.selectOneByPlanNo(surgicalPlanPO.getPlanNo()) == null, "方案编号已存在");
        }
        validateSurgicalPlanReferences(
                surgicalPlanPO.getCaseId() == null ? existPO.getCaseId() : surgicalPlanPO.getCaseId(),
                surgicalPlanPO.getPatientId() == null ? existPO.getPatientId() : surgicalPlanPO.getPatientId(),
                surgicalPlanPO.getOwnerUserId() == null ? existPO.getOwnerUserId() : surgicalPlanPO.getOwnerUserId()
        );
        SurgicalPlanPO beforePO = surgicalPlanMapper.selectOneById(surgicalPlanPO.getId());
        surgicalPlanMapper.updateSelective(surgicalPlanPO);
        SurgicalPlanPO afterPO = surgicalPlanMapper.selectOneById(surgicalPlanPO.getId());
        auditTraceAutoService.logUpdate("SURGICAL_PLAN", afterPO.getId(), null, null, "更新手术方案主记录", beforePO, afterPO);
        return afterPO;
    }

    public SurgicalPlanPO getSurgicalPlanDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "方案ID不能为空");
        SurgicalPlanPO surgicalPlanPO = surgicalPlanMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(surgicalPlanPO, "手术方案不存在");
        return surgicalPlanPO;
    }

    public PageResult<SurgicalPlanPO> querySurgicalPlanList(Long caseId, Long patientId, Integer status,
                                                            Integer planType, String keywords, Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<SurgicalPlanPO> result = surgicalPlanMapper.search(caseId, patientId, status, planType, keywords, offset, currentPageSize);
        int total = surgicalPlanMapper.searchCount(caseId, patientId, status, planType, keywords);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    public SurgicalPlanVersionPO getSurgicalPlanVersionDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "方案版本ID不能为空");
        SurgicalPlanVersionPO surgicalPlanVersionPO = surgicalPlanVersionMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(surgicalPlanVersionPO, "方案版本不存在");
        return surgicalPlanVersionPO;
    }

    public List<SurgicalPlanVersionPO> querySurgicalPlanVersionList(Long planId) {
        CheckUtil.Biz.INSTANCE.noNull(planId, "方案ID不能为空");
        CheckUtil.Biz.INSTANCE.noNull(surgicalPlanMapper.selectOneById(planId), "手术方案不存在");
        return surgicalPlanVersionMapper.selectAllByPlanId(planId);
    }

    public SurgicalPlanVersionPO createSurgicalPlanVersion(SurgicalPlanVersionPO surgicalPlanVersionPO) {
        normalizeSurgicalPlanVersionFields(surgicalPlanVersionPO);
        CheckUtil.Biz.INSTANCE
                .noNull(surgicalPlanVersionPO, "手术方案版本不能为空")
                .noNull(surgicalPlanVersionPO.getPlanId(), "方案ID不能为空")
                .strNotBlank(surgicalPlanVersionPO.getPlanContent(), "方案内容不能为空");

        SurgicalPlanPO surgicalPlanPO = surgicalPlanMapper.selectOneById(surgicalPlanVersionPO.getPlanId());
        CheckUtil.Biz.INSTANCE.noNull(surgicalPlanPO, "手术方案不存在");
        if (surgicalPlanVersionPO.getSourceVersionId() != null) {
            SurgicalPlanVersionPO sourceVersionPO = surgicalPlanVersionMapper.selectOneById(surgicalPlanVersionPO.getSourceVersionId());
            CheckUtil.Biz.INSTANCE
                    .noNull(sourceVersionPO, "来源版本不存在")
                    .isTrue(surgicalPlanPO.getId().equals(sourceVersionPO.getPlanId()), "来源版本不属于当前方案");
        }
        if (surgicalPlanVersionPO.getCreatedBy() != null) {
            CheckUtil.Biz.INSTANCE.noNull(sysUserMapper.selectOneById(surgicalPlanVersionPO.getCreatedBy()), "版本创建人不存在");
        }
        Integer maxVersionNo = surgicalPlanVersionMapper.selectMaxVersionNoByPlanId(surgicalPlanVersionPO.getPlanId());
        surgicalPlanVersionPO.setVersionNo((maxVersionNo == null ? 0 : maxVersionNo) + 1);
        if (surgicalPlanVersionPO.getStatus() == null) {
            surgicalPlanVersionPO.setStatus(1);
        }
        surgicalPlanVersionPO.setIsCurrent(0);
        surgicalPlanVersionMapper.insertSelective(surgicalPlanVersionPO);
        SurgicalPlanVersionPO createdPO = surgicalPlanVersionMapper.selectOneByPlanIdAndVersionNo(surgicalPlanVersionPO.getPlanId(), surgicalPlanVersionPO.getVersionNo());
        auditTraceAutoService.logCreate("SURGICAL_PLAN", createdPO.getPlanId(),
                "SURGICAL_PLAN_VERSION", createdPO.getId(), "新增手术方案版本", createdPO);
        return createdPO;
    }

    @Transactional(rollbackFor = Exception.class)
    public SurgicalPlanVersionPO publishSurgicalPlanVersion(Long versionId, Long reviewedBy, Long publishedBy) {
        CheckUtil.Biz.INSTANCE.noNull(versionId, "方案版本ID不能为空");
        SurgicalPlanVersionPO surgicalPlanVersionPO = surgicalPlanVersionMapper.selectOneById(versionId);
        CheckUtil.Biz.INSTANCE.noNull(surgicalPlanVersionPO, "方案版本不存在");
        if (reviewedBy != null) {
            CheckUtil.Biz.INSTANCE.noNull(sysUserMapper.selectOneById(reviewedBy), "审核人不存在");
        }
        if (publishedBy != null) {
            CheckUtil.Biz.INSTANCE.noNull(sysUserMapper.selectOneById(publishedBy), "发布人不存在");
        }

        SurgicalPlanVersionPO beforeVersionPO = surgicalPlanVersionMapper.selectOneById(versionId);
        surgicalPlanVersionMapper.clearCurrentByPlanId(surgicalPlanVersionPO.getPlanId());

        SurgicalPlanVersionPO updateVersionPO = new SurgicalPlanVersionPO();
        updateVersionPO.setId(versionId);
        updateVersionPO.setIsCurrent(1);
        updateVersionPO.setStatus(3);
        updateVersionPO.setReviewedBy(reviewedBy);
        updateVersionPO.setPublishedBy(publishedBy);
        updateVersionPO.setPublishedTime(new Date());
        surgicalPlanVersionMapper.updateSelective(updateVersionPO);

        SurgicalPlanPO updatePlanPO = new SurgicalPlanPO();
        updatePlanPO.setId(surgicalPlanVersionPO.getPlanId());
        updatePlanPO.setCurrentVersionId(versionId);
        updatePlanPO.setStatus(2);
        surgicalPlanMapper.updateSelective(updatePlanPO);

        SurgicalPlanPO surgicalPlanPO = surgicalPlanMapper.selectOneById(surgicalPlanVersionPO.getPlanId());
        PatientCasePO updateCasePO = new PatientCasePO();
        updateCasePO.setId(surgicalPlanPO.getCaseId());
        updateCasePO.setCurrentPlanVersionId(versionId);
        patientCaseMapper.updateSelective(updateCasePO);

        SurgicalPlanVersionPO afterVersionPO = surgicalPlanVersionMapper.selectOneById(versionId);
        auditTraceAutoService.logPublish("SURGICAL_PLAN", surgicalPlanVersionPO.getPlanId(),
                "SURGICAL_PLAN_VERSION", versionId, "发布手术方案版本", beforeVersionPO, afterVersionPO);
        return afterVersionPO;
    }

    private void validateSurgicalPlanReferences(Long caseId, Long patientId, Long ownerUserId) {
        PatientCasePO patientCasePO = patientCaseMapper.selectOneById(caseId);
        CheckUtil.Biz.INSTANCE
                .noNull(patientCasePO, "病例不存在")
                .noNull(patientMapper.selectOneById(patientId), "患者不存在")
                .isTrue(patientId.equals(patientCasePO.getPatientId()), "方案中的患者与病例归属不一致");
        if (ownerUserId != null) {
            CheckUtil.Biz.INSTANCE.noNull(sysUserMapper.selectOneById(ownerUserId), "方案负责人不存在");
        }
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }

    private void normalizeSurgicalPlanFields(SurgicalPlanPO surgicalPlanPO) {
        if (surgicalPlanPO == null) {
            return;
        }
        surgicalPlanPO.setPlanNo(trimToNull(surgicalPlanPO.getPlanNo()));
        surgicalPlanPO.setPlanName(trimToNull(surgicalPlanPO.getPlanName()));
        surgicalPlanPO.setRemark(trimToNull(surgicalPlanPO.getRemark()));
    }

    private void normalizeSurgicalPlanVersionFields(SurgicalPlanVersionPO surgicalPlanVersionPO) {
        if (surgicalPlanVersionPO == null) {
            return;
        }
        surgicalPlanVersionPO.setPlanSummary(trimToNull(surgicalPlanVersionPO.getPlanSummary()));
        surgicalPlanVersionPO.setPlanContent(trimToNull(surgicalPlanVersionPO.getPlanContent()));
        surgicalPlanVersionPO.setPlanHash(trimToNull(surgicalPlanVersionPO.getPlanHash()));
        surgicalPlanVersionPO.setRemark(trimToNull(surgicalPlanVersionPO.getRemark()));
    }

    private String trimToNull(String value) {
        return StringUtils.isBlank(value) ? null : value.trim();
    }
}
