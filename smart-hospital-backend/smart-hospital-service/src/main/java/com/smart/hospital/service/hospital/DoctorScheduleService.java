package com.smart.hospital.service.hospital;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.hospital.mapper.DepartmentMapper;
import com.smart.hospital.dao.hospital.mapper.DoctorMapper;
import com.smart.hospital.dao.hospital.mapper.DoctorScheduleMapper;
import com.smart.hospital.dao.hospital.pojo.DepartmentPO;
import com.smart.hospital.dao.hospital.pojo.DoctorPO;
import com.smart.hospital.dao.hospital.pojo.DoctorSchedulePO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 医生排班服务。
 */
@Service
public class DoctorScheduleService {

    @Autowired
    private DoctorScheduleMapper doctorScheduleMapper;

    @Autowired
    private DoctorMapper doctorMapper;

    @Autowired
    private DepartmentMapper departmentMapper;

    public DoctorSchedulePO createSchedule(DoctorSchedulePO schedulePO) {
        validateScheduleForCreate(schedulePO);
        DoctorSchedulePO existPO = doctorScheduleMapper.selectOneByDoctorIdAndScheduleDateAndTimeSlot(
                schedulePO.getDoctorId(), schedulePO.getScheduleDate(), schedulePO.getTimeSlot());
        CheckUtil.Biz.INSTANCE.isTrue(existPO == null, "当前医生该时段排班已存在");
        if (schedulePO.getSourceUsed() == null) {
            schedulePO.setSourceUsed(0);
        }
        if (schedulePO.getStatus() == null) {
            schedulePO.setStatus(1);
        }
        doctorScheduleMapper.insertSelective(schedulePO);
        return schedulePO;
    }

    public DoctorSchedulePO updateSchedule(DoctorSchedulePO schedulePO) {
        CheckUtil.Biz.INSTANCE
                .noNull(schedulePO, "排班信息不能为空")
                .noNull(schedulePO.getId(), "排班ID不能为空");
        DoctorSchedulePO existPO = doctorScheduleMapper.selectOneById(schedulePO.getId());
        CheckUtil.Biz.INSTANCE.noNull(existPO, "排班不存在");
        Long doctorId = schedulePO.getDoctorId() == null ? existPO.getDoctorId() : schedulePO.getDoctorId();
        Long departmentId = schedulePO.getDepartmentId() == null ? existPO.getDepartmentId() : schedulePO.getDepartmentId();
        Date scheduleDate = schedulePO.getScheduleDate() == null ? existPO.getScheduleDate() : schedulePO.getScheduleDate();
        Integer timeSlot = schedulePO.getTimeSlot() == null ? existPO.getTimeSlot() : schedulePO.getTimeSlot();
        validateDoctorAndDepartment(doctorId, departmentId);
        DoctorSchedulePO duplicatePO = doctorScheduleMapper.selectOneByDoctorIdAndScheduleDateAndTimeSlot(doctorId, scheduleDate, timeSlot);
        if (duplicatePO != null && !duplicatePO.getId().equals(schedulePO.getId())) {
            throw new com.smart.hospital.common.exception.CommonBizException("当前医生该时段排班已存在");
        }
        Integer sourceUsed = schedulePO.getSourceUsed() == null ? existPO.getSourceUsed() : schedulePO.getSourceUsed();
        Integer sourceTotal = schedulePO.getSourceTotal() == null ? existPO.getSourceTotal() : schedulePO.getSourceTotal();
        CheckUtil.Biz.INSTANCE
                .noNull(sourceTotal, "总号源不能为空")
                .isTrue(sourceTotal >= 0, "总号源不能为负数")
                .isTrue(sourceUsed <= sourceTotal, "总号源不能小于已用号源");
        doctorScheduleMapper.updateSelective(schedulePO);
        return doctorScheduleMapper.selectOneById(schedulePO.getId());
    }

    public DoctorSchedulePO getScheduleDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "排班ID不能为空");
        DoctorSchedulePO schedulePO = doctorScheduleMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(schedulePO, "排班不存在");
        return schedulePO;
    }

    public PageResult<DoctorSchedulePO> queryScheduleList(Long departmentId, Long doctorId, Integer status,
                                                          Date beginScheduleDate, Date endScheduleDate,
                                                          Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<DoctorSchedulePO> result = doctorScheduleMapper.search(departmentId, doctorId, status, beginScheduleDate, endScheduleDate, offset, currentPageSize);
        int total = doctorScheduleMapper.searchCount(departmentId, doctorId, status, beginScheduleDate, endScheduleDate);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    public List<DoctorSchedulePO> queryAvailableSchedules(Long departmentId, Date scheduleDate) {
        CheckUtil.Biz.INSTANCE
                .noNull(departmentId, "科室ID不能为空")
                .noNull(scheduleDate, "排班日期不能为空");
        return doctorScheduleMapper.selectAllByDepartmentIdAndScheduleDateAndStatus(departmentId, scheduleDate, 1);
    }

    public Boolean closeSchedule(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "排班ID不能为空");
        DoctorSchedulePO existPO = doctorScheduleMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(existPO, "排班不存在");
        DoctorSchedulePO updatePO = new DoctorSchedulePO();
        updatePO.setId(id);
        updatePO.setStatus(0);
        doctorScheduleMapper.updateSelective(updatePO);
        return Boolean.TRUE;
    }

    private void validateScheduleForCreate(DoctorSchedulePO schedulePO) {
        CheckUtil.Biz.INSTANCE
                .noNull(schedulePO, "排班信息不能为空")
                .noNull(schedulePO.getDoctorId(), "医生不能为空")
                .noNull(schedulePO.getDepartmentId(), "科室不能为空")
                .noNull(schedulePO.getScheduleDate(), "排班日期不能为空")
                .noNull(schedulePO.getTimeSlot(), "时段不能为空")
                .noNull(schedulePO.getSourceTotal(), "总号源不能为空")
                .isTrue(schedulePO.getSourceTotal() >= 0, "总号源不能为负数");
        validateDoctorAndDepartment(schedulePO.getDoctorId(), schedulePO.getDepartmentId());
    }

    private void validateDoctorAndDepartment(Long doctorId, Long departmentId) {
        DoctorPO doctorPO = doctorMapper.selectOneById(doctorId);
        DepartmentPO departmentPO = departmentMapper.selectOneById(departmentId);
        CheckUtil.Biz.INSTANCE
                .noNull(doctorPO, "医生不存在")
                .noNull(departmentPO, "科室不存在")
                .isTrue(Integer.valueOf(1).equals(doctorPO.getStatus()), "医生已停用")
                .isTrue(Integer.valueOf(1).equals(departmentPO.getStatus()), "科室已停用")
                .isTrue(departmentId.equals(doctorPO.getDepartmentId()), "医生与科室归属不一致");
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }
}
