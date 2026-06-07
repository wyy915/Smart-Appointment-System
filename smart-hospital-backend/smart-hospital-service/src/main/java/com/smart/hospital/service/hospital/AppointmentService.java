package com.smart.hospital.service.hospital;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.hospital.mapper.AppointmentMapper;
import com.smart.hospital.dao.hospital.mapper.DoctorScheduleMapper;
import com.smart.hospital.dao.hospital.mapper.PatientMapper;
import com.smart.hospital.dao.hospital.pojo.AppointmentPO;
import com.smart.hospital.dao.hospital.pojo.DoctorSchedulePO;
import com.smart.hospital.dao.hospital.pojo.PatientPO;
import com.smart.hospital.service.snowflake.SnowflakeIdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 挂号预约服务。
 */
@Service
public class AppointmentService {

    private static final int STATUS_PENDING_PAYMENT = 1;
    private static final int STATUS_WAITING_VISIT = 2;
    private static final int STATUS_COMPLETED = 3;
    private static final int STATUS_CANCELLED = 4;

    @Autowired
    private AppointmentMapper appointmentMapper;

    @Autowired
    private DoctorScheduleMapper doctorScheduleMapper;

    @Autowired
    private PatientMapper patientMapper;

    @Transactional(rollbackFor = Exception.class)
    public AppointmentPO createAppointment(AppointmentPO reqPO) {
        CheckUtil.Biz.INSTANCE
                .noNull(reqPO, "预约信息不能为空")
                .noNull(reqPO.getPatientId(), "患者不能为空")
                .noNull(reqPO.getScheduleId(), "排班不能为空");

        PatientPO patientPO = patientMapper.selectOneById(reqPO.getPatientId());
        DoctorSchedulePO schedulePO = doctorScheduleMapper.selectOneById(reqPO.getScheduleId());
        CheckUtil.Biz.INSTANCE
                .noNull(patientPO, "患者不存在")
                .noNull(schedulePO, "排班不存在")
                .isTrue(Integer.valueOf(1).equals(patientPO.getStatus()), "患者已停用")
                .isTrue(Integer.valueOf(1).equals(schedulePO.getStatus()), "当前排班不可预约");

        AppointmentPO duplicatePO = appointmentMapper.selectOneActiveByPatientIdAndScheduleId(reqPO.getPatientId(), reqPO.getScheduleId());
        CheckUtil.Biz.INSTANCE.isTrue(duplicatePO == null, "当前患者已存在有效预约");

        int affectedRows = doctorScheduleMapper.increaseSourceUsedIfAvailable(reqPO.getScheduleId());
        CheckUtil.Biz.INSTANCE.isTrue(affectedRows == 1, "当前号源不足");

        Integer maxQueueNo = appointmentMapper.selectMaxQueueNoByScheduleId(reqPO.getScheduleId());
        AppointmentPO appointmentPO = new AppointmentPO();
        appointmentPO.setAppointmentNo(String.valueOf(SnowflakeIdUtils.nextId()));
        appointmentPO.setPatientId(reqPO.getPatientId());
        appointmentPO.setScheduleId(reqPO.getScheduleId());
        appointmentPO.setDoctorId(schedulePO.getDoctorId());
        appointmentPO.setDepartmentId(schedulePO.getDepartmentId());
        appointmentPO.setAppointmentDate(schedulePO.getScheduleDate());
        appointmentPO.setTimeSlot(schedulePO.getTimeSlot());
        appointmentPO.setQueueNo((maxQueueNo == null ? 0 : maxQueueNo) + 1);
        appointmentPO.setRegistrationFee(schedulePO.getRegistrationFee());
        appointmentPO.setStatus(STATUS_PENDING_PAYMENT);
        appointmentPO.setSymptomDesc(reqPO.getSymptomDesc());
        appointmentPO.setRemark(reqPO.getRemark());
        appointmentPO.setOrderTime(new Date());
        appointmentMapper.insertSelective(appointmentPO);
        return appointmentPO;
    }

    @Transactional(rollbackFor = Exception.class)
    public Boolean cancelAppointment(Long appointmentId, String cancelReason) {
        CheckUtil.Biz.INSTANCE.noNull(appointmentId, "预约ID不能为空");
        AppointmentPO existPO = appointmentMapper.selectOneById(appointmentId);
        CheckUtil.Biz.INSTANCE
                .noNull(existPO, "预约不存在")
                .isTrue(STATUS_PENDING_PAYMENT == existPO.getStatus() || STATUS_WAITING_VISIT == existPO.getStatus(), "当前状态不允许取消预约");

        AppointmentPO updatePO = new AppointmentPO();
        updatePO.setId(appointmentId);
        updatePO.setStatus(STATUS_CANCELLED);
        updatePO.setCancelReason(cancelReason);
        updatePO.setFinishTime(new Date());
        appointmentMapper.updateSelective(updatePO);
        doctorScheduleMapper.decreaseSourceUsedIfPossible(existPO.getScheduleId());
        return Boolean.TRUE;
    }

    public AppointmentPO getAppointmentDetail(Long appointmentId) {
        CheckUtil.Biz.INSTANCE.noNull(appointmentId, "预约ID不能为空");
        AppointmentPO appointmentPO = appointmentMapper.selectOneById(appointmentId);
        CheckUtil.Biz.INSTANCE.noNull(appointmentPO, "预约不存在");
        return appointmentPO;
    }

    public PageResult<AppointmentPO> queryAppointmentList(Long patientId, Long doctorId, Long departmentId, Integer status,
                                                          Date beginAppointmentDate, Date endAppointmentDate,
                                                          Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<AppointmentPO> result = appointmentMapper.search(patientId, doctorId, departmentId, status,
                beginAppointmentDate, endAppointmentDate, offset, currentPageSize);
        int total = appointmentMapper.searchCount(patientId, doctorId, departmentId, status,
                beginAppointmentDate, endAppointmentDate);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    public Boolean markAppointmentPaid(Long appointmentId) {
        CheckUtil.Biz.INSTANCE.noNull(appointmentId, "预约ID不能为空");
        AppointmentPO existPO = appointmentMapper.selectOneById(appointmentId);
        CheckUtil.Biz.INSTANCE
                .noNull(existPO, "预约不存在")
                .isTrue(STATUS_PENDING_PAYMENT == existPO.getStatus(), "当前状态不允许支付");

        AppointmentPO updatePO = new AppointmentPO();
        updatePO.setId(appointmentId);
        updatePO.setStatus(STATUS_WAITING_VISIT);
        updatePO.setPayTime(new Date());
        appointmentMapper.updateSelective(updatePO);
        return Boolean.TRUE;
    }

    public Boolean markAppointmentVisited(Long appointmentId) {
        CheckUtil.Biz.INSTANCE.noNull(appointmentId, "预约ID不能为空");
        AppointmentPO existPO = appointmentMapper.selectOneById(appointmentId);
        CheckUtil.Biz.INSTANCE
                .noNull(existPO, "预约不存在")
                .isTrue(STATUS_WAITING_VISIT == existPO.getStatus(), "当前状态不允许接诊");
        AppointmentPO updatePO = new AppointmentPO();
        updatePO.setId(appointmentId);
        updatePO.setVisitTime(new Date());
        appointmentMapper.updateSelective(updatePO);
        return Boolean.TRUE;
    }

    public Boolean markAppointmentCompleted(Long appointmentId) {
        CheckUtil.Biz.INSTANCE.noNull(appointmentId, "预约ID不能为空");
        AppointmentPO existPO = appointmentMapper.selectOneById(appointmentId);
        CheckUtil.Biz.INSTANCE
                .noNull(existPO, "预约不存在")
                .isTrue(STATUS_WAITING_VISIT == existPO.getStatus() || STATUS_COMPLETED == existPO.getStatus(), "当前状态不允许完成");
        AppointmentPO updatePO = new AppointmentPO();
        updatePO.setId(appointmentId);
        updatePO.setStatus(STATUS_COMPLETED);
        if (existPO.getVisitTime() == null) {
            updatePO.setVisitTime(new Date());
        }
        updatePO.setFinishTime(new Date());
        appointmentMapper.updateSelective(updatePO);
        return Boolean.TRUE;
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }
}
