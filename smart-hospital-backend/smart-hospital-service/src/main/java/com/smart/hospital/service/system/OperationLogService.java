package com.smart.hospital.service.system;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.system.mapper.SysOperationLogMapper;
import com.smart.hospital.dao.system.pojo.SysOperationLogPO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 操作日志服务。
 */
@Service
public class OperationLogService {

    @Autowired
    private SysOperationLogMapper sysOperationLogMapper;

    public Long createLog(SysOperationLogPO logPO) {
        CheckUtil.Biz.INSTANCE.noNull(logPO, "日志对象不能为空");
        sysOperationLogMapper.insertSelective(logPO);
        return logPO.getId();
    }

    public PageResult<SysOperationLogPO> queryLogList(Long userId, String moduleName, Integer operationStatus,
                                                      Date beginCreateTime, Date endCreateTime,
                                                      Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<SysOperationLogPO> result = sysOperationLogMapper.search(userId, moduleName, operationStatus,
                beginCreateTime, endCreateTime, offset, currentPageSize);
        int total = sysOperationLogMapper.searchCount(userId, moduleName, operationStatus, beginCreateTime, endCreateTime);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }
}
