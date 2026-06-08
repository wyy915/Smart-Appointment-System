package com.smart.hospital.service.trace;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.smart.hospital.dao.system.pojo.SysUserPO;
import com.smart.hospital.dao.trace.pojo.AuditTraceLogPO;
import com.smart.hospital.service.auth.utils.AuthRequestContextUtil;
import com.smart.hospital.service.system.SystemRoleService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 自动审计记录服务。
 */
@Service
public class AuditTraceAutoService {

    @Autowired
    private AuditTraceService auditTraceService;

    @Autowired
    private SystemRoleService systemRoleService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public void logCreate(String businessType, Long businessId, String versionType, Long versionId, String actionDesc, Object afterSnapshot) {
        createAuditLog(businessType, businessId, versionType, versionId, "CREATE", actionDesc, null, afterSnapshot);
    }

    public void logUpdate(String businessType, Long businessId, String versionType, Long versionId, String actionDesc, Object beforeSnapshot, Object afterSnapshot) {
        createAuditLog(businessType, businessId, versionType, versionId, "UPDATE", actionDesc, beforeSnapshot, afterSnapshot);
    }

    public void logPublish(String businessType, Long businessId, String versionType, Long versionId, String actionDesc, Object beforeSnapshot, Object afterSnapshot) {
        createAuditLog(businessType, businessId, versionType, versionId, "PUBLISH", actionDesc, beforeSnapshot, afterSnapshot);
    }

    private void createAuditLog(String businessType, Long businessId, String versionType, Long versionId, String actionType,
                                String actionDesc, Object beforeSnapshot, Object afterSnapshot) {
        AuditTraceLogPO auditTraceLogPO = new AuditTraceLogPO();
        auditTraceLogPO.setBusinessType(businessType);
        auditTraceLogPO.setBusinessId(businessId);
        auditTraceLogPO.setVersionType(versionType);
        auditTraceLogPO.setVersionId(versionId);
        auditTraceLogPO.setActionType(actionType);
        auditTraceLogPO.setActionDesc(actionDesc);
        SysUserPO currentUser = AuthRequestContextUtil.getCurrentUser();
        if (currentUser != null) {
            auditTraceLogPO.setOperatorUserId(currentUser.getId());
            List<String> roleCodes = systemRoleService.getRoleCodesByUserId(currentUser.getId());
            auditTraceLogPO.setOperatorRoleCode(String.join(",", roleCodes));
        }
        HttpServletRequest request = currentRequest();
        if (request != null) {
            auditTraceLogPO.setRequestUri(request.getRequestURI());
            auditTraceLogPO.setTraceId(request.getHeader("X-Trace-Id"));
        }
        auditTraceLogPO.setBeforeSnapshot(toJson(beforeSnapshot));
        auditTraceLogPO.setAfterSnapshot(toJson(afterSnapshot));
        auditTraceService.createAuditTraceLog(auditTraceLogPO);
    }

    private HttpServletRequest currentRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return attributes == null ? null : attributes.getRequest();
    }

    private String toJson(Object value) {
        if (value == null) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(value);
        } catch (JsonProcessingException e) {
            return StringUtils.abbreviate(String.valueOf(value), 2000);
        }
    }
}
