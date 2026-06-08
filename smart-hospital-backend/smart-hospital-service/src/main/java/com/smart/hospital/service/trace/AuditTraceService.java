package com.smart.hospital.service.trace;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.system.mapper.SysUserMapper;
import com.smart.hospital.dao.trace.mapper.AuditTraceLogMapper;
import com.smart.hospital.dao.trace.pojo.AuditTraceLogPO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 审计追溯日志服务。
 */
@Service
public class AuditTraceService {

    @Autowired
    private AuditTraceLogMapper auditTraceLogMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    public AuditTraceLogPO createAuditTraceLog(AuditTraceLogPO auditTraceLogPO) {
        normalizeAuditTraceFields(auditTraceLogPO);
        CheckUtil.Biz.INSTANCE
                .noNull(auditTraceLogPO, "审计日志不能为空")
                .strNotBlank(auditTraceLogPO.getBusinessType(), "业务类型不能为空")
                .noNull(auditTraceLogPO.getBusinessId(), "业务ID不能为空")
                .strNotBlank(auditTraceLogPO.getActionType(), "动作类型不能为空");

        if (auditTraceLogPO.getOperatorUserId() != null) {
            CheckUtil.Biz.INSTANCE.noNull(sysUserMapper.selectOneById(auditTraceLogPO.getOperatorUserId()), "操作用户不存在");
        }
        auditTraceLogMapper.insertSelective(auditTraceLogPO);
        return auditTraceLogPO;
    }

    public AuditTraceLogPO getAuditTraceDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "审计日志ID不能为空");
        AuditTraceLogPO auditTraceLogPO = auditTraceLogMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(auditTraceLogPO, "审计日志不存在");
        return auditTraceLogPO;
    }

    public PageResult<AuditTraceLogPO> queryAuditTraceList(String businessType, Long businessId, String versionType, Long versionId,
                                                           String actionType, Long operatorUserId,
                                                           Date beginCreateTime, Date endCreateTime,
                                                           Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<AuditTraceLogPO> result = auditTraceLogMapper.search(businessType, businessId, versionType, versionId,
                actionType, operatorUserId, beginCreateTime, endCreateTime, offset, currentPageSize);
        int total = auditTraceLogMapper.searchCount(businessType, businessId, versionType, versionId,
                actionType, operatorUserId, beginCreateTime, endCreateTime);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }

    private void normalizeAuditTraceFields(AuditTraceLogPO auditTraceLogPO) {
        if (auditTraceLogPO == null) {
            return;
        }
        auditTraceLogPO.setBusinessType(trimToNull(auditTraceLogPO.getBusinessType()));
        auditTraceLogPO.setVersionType(trimToNull(auditTraceLogPO.getVersionType()));
        auditTraceLogPO.setActionType(trimToNull(auditTraceLogPO.getActionType()));
        auditTraceLogPO.setActionDesc(trimToNull(auditTraceLogPO.getActionDesc()));
        auditTraceLogPO.setOperatorRoleCode(trimToNull(auditTraceLogPO.getOperatorRoleCode()));
        auditTraceLogPO.setRequestUri(trimToNull(auditTraceLogPO.getRequestUri()));
        auditTraceLogPO.setTraceId(trimToNull(auditTraceLogPO.getTraceId()));
        auditTraceLogPO.setBeforeSnapshot(trimToNull(auditTraceLogPO.getBeforeSnapshot()));
        auditTraceLogPO.setAfterSnapshot(trimToNull(auditTraceLogPO.getAfterSnapshot()));
    }

    private String trimToNull(String value) {
        return StringUtils.isBlank(value) ? null : value.trim();
    }
}
