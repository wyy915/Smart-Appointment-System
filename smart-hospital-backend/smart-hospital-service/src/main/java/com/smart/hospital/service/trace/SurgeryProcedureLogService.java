package com.smart.hospital.service.trace;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.surgery.mapper.SurgerySessionMapper;
import com.smart.hospital.dao.system.mapper.SysUserMapper;
import com.smart.hospital.dao.trace.mapper.SurgeryProcedureLogMapper;
import com.smart.hospital.dao.trace.pojo.SurgeryProcedureLogPO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 手术过程日志服务。
 */
@Service
public class SurgeryProcedureLogService {

    @Autowired
    private SurgeryProcedureLogMapper surgeryProcedureLogMapper;

    @Autowired
    private SurgerySessionMapper surgerySessionMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private AuditTraceAutoService auditTraceAutoService;

    public SurgeryProcedureLogPO createProcedureLog(SurgeryProcedureLogPO surgeryProcedureLogPO) {
        normalizeProcedureLogFields(surgeryProcedureLogPO);
        CheckUtil.Biz.INSTANCE
                .noNull(surgeryProcedureLogPO, "手术过程日志不能为空")
                .noNull(surgeryProcedureLogPO.getSessionId(), "会话ID不能为空")
                .strNotBlank(surgeryProcedureLogPO.getEventType(), "事件类型不能为空")
                .strNotBlank(surgeryProcedureLogPO.getEventContent(), "事件内容不能为空");

        CheckUtil.Biz.INSTANCE.noNull(surgerySessionMapper.selectOneById(surgeryProcedureLogPO.getSessionId()), "手术会话不存在");
        if (surgeryProcedureLogPO.getOperatorId() != null) {
            CheckUtil.Biz.INSTANCE.noNull(sysUserMapper.selectOneById(surgeryProcedureLogPO.getOperatorId()), "操作用户不存在");
        }
        if (surgeryProcedureLogPO.getEventLevel() == null) {
            surgeryProcedureLogPO.setEventLevel(1);
        }
        if (surgeryProcedureLogPO.getLogTime() == null) {
            surgeryProcedureLogPO.setLogTime(new Date());
        }
        surgeryProcedureLogMapper.insertSelective(surgeryProcedureLogPO);
        auditTraceAutoService.logCreate("SURGERY_SESSION", surgeryProcedureLogPO.getSessionId(),
                "SURGERY_PROCEDURE_LOG", surgeryProcedureLogPO.getId(), "新增手术过程日志", surgeryProcedureLogPO);
        return surgeryProcedureLogPO;
    }

    public SurgeryProcedureLogPO getProcedureLogDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "过程日志ID不能为空");
        SurgeryProcedureLogPO surgeryProcedureLogPO = surgeryProcedureLogMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(surgeryProcedureLogPO, "手术过程日志不存在");
        return surgeryProcedureLogPO;
    }

    public PageResult<SurgeryProcedureLogPO> queryProcedureLogList(Long sessionId, String eventType, Integer eventLevel,
                                                                   Long operatorId, Date beginLogTime, Date endLogTime,
                                                                   Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<SurgeryProcedureLogPO> result = surgeryProcedureLogMapper.search(sessionId, eventType, eventLevel,
                operatorId, beginLogTime, endLogTime, offset, currentPageSize);
        int total = surgeryProcedureLogMapper.searchCount(sessionId, eventType, eventLevel, operatorId, beginLogTime, endLogTime);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }

    private void normalizeProcedureLogFields(SurgeryProcedureLogPO surgeryProcedureLogPO) {
        if (surgeryProcedureLogPO == null) {
            return;
        }
        surgeryProcedureLogPO.setStepCode(trimToNull(surgeryProcedureLogPO.getStepCode()));
        surgeryProcedureLogPO.setStepName(trimToNull(surgeryProcedureLogPO.getStepName()));
        surgeryProcedureLogPO.setEventType(trimToNull(surgeryProcedureLogPO.getEventType()));
        surgeryProcedureLogPO.setEventContent(trimToNull(surgeryProcedureLogPO.getEventContent()));
        surgeryProcedureLogPO.setRelatedVersionType(trimToNull(surgeryProcedureLogPO.getRelatedVersionType()));
    }

    private String trimToNull(String value) {
        return StringUtils.isBlank(value) ? null : value.trim();
    }
}
