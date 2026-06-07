package com.smart.hospital.service.hospital;

import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.hospital.mapper.AppointmentMapper;
import com.smart.hospital.dao.hospital.mapper.MedicalRecordMapper;
import com.smart.hospital.dao.hospital.pojo.AppointmentPO;
import com.smart.hospital.dao.hospital.pojo.MedicalRecordPO;
import com.smart.hospital.service.snowflake.SnowflakeIdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 病历服务。
 */
@Service
public class MedicalRecordService {

    private static final int APPOINTMENT_STATUS_WAITING_VISIT = 2;
    private static final int APPOINTMENT_STATUS_COMPLETED = 3;

    @Autowired
    private MedicalRecordMapper medicalRecordMapper;

    @Autowired
    private AppointmentMapper appointmentMapper;

    @Autowired
    private AppointmentService appointmentService;

    @Transactional(rollbackFor = Exception.class)
    public MedicalRecordPO createMedicalRecord(MedicalRecordPO recordPO) {
        CheckUtil.Biz.INSTANCE
                .noNull(recordPO, "病历信息不能为空")
                .noNull(recordPO.getAppointmentId(), "预约ID不能为空")
                .strNotBlank(recordPO.getPreliminaryDiagnosis(), "初步诊断不能为空");

        AppointmentPO appointmentPO = appointmentMapper.selectOneById(recordPO.getAppointmentId());
        MedicalRecordPO existPO = medicalRecordMapper.selectOneByAppointmentId(recordPO.getAppointmentId());
        CheckUtil.Biz.INSTANCE
                .noNull(appointmentPO, "预约不存在")
                .isTrue(APPOINTMENT_STATUS_WAITING_VISIT == appointmentPO.getStatus() || APPOINTMENT_STATUS_COMPLETED == appointmentPO.getStatus(), "当前预约状态不允许写病历")
                .isTrue(existPO == null, "当前预约已存在病历");

        MedicalRecordPO savePO = new MedicalRecordPO();
        savePO.setRecordNo(String.valueOf(SnowflakeIdUtils.nextId()));
        savePO.setAppointmentId(appointmentPO.getId());
        savePO.setPatientId(appointmentPO.getPatientId());
        savePO.setDoctorId(appointmentPO.getDoctorId());
        savePO.setDepartmentId(appointmentPO.getDepartmentId());
        savePO.setChiefComplaint(recordPO.getChiefComplaint());
        savePO.setPresentIllness(recordPO.getPresentIllness());
        savePO.setPastHistory(recordPO.getPastHistory());
        savePO.setAllergyHistory(recordPO.getAllergyHistory());
        savePO.setPhysicalExam(recordPO.getPhysicalExam());
        savePO.setPreliminaryDiagnosis(recordPO.getPreliminaryDiagnosis());
        savePO.setTreatmentAdvice(recordPO.getTreatmentAdvice());
        savePO.setVisitTime(recordPO.getVisitTime() == null ? new Date() : recordPO.getVisitTime());
        savePO.setStatus(recordPO.getStatus() == null ? 1 : recordPO.getStatus());
        medicalRecordMapper.insertSelective(savePO);
        appointmentService.markAppointmentCompleted(appointmentPO.getId());
        return savePO;
    }

    public MedicalRecordPO updateMedicalRecord(MedicalRecordPO recordPO) {
        CheckUtil.Biz.INSTANCE
                .noNull(recordPO, "病历信息不能为空")
                .noNull(recordPO.getId(), "病历ID不能为空");
        MedicalRecordPO existPO = medicalRecordMapper.selectOneById(recordPO.getId());
        CheckUtil.Biz.INSTANCE.noNull(existPO, "病历不存在");
        medicalRecordMapper.updateSelective(recordPO);
        return medicalRecordMapper.selectOneById(recordPO.getId());
    }

    public MedicalRecordPO getMedicalRecordDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "病历ID不能为空");
        MedicalRecordPO recordPO = medicalRecordMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(recordPO, "病历不存在");
        return recordPO;
    }

    public List<MedicalRecordPO> queryMedicalRecordsByPatient(Long patientId) {
        CheckUtil.Biz.INSTANCE.noNull(patientId, "患者ID不能为空");
        return medicalRecordMapper.selectAllByPatientId(patientId);
    }

    public List<MedicalRecordPO> queryMedicalRecordsByDoctor(Long doctorId) {
        CheckUtil.Biz.INSTANCE.noNull(doctorId, "医生ID不能为空");
        return medicalRecordMapper.selectAllByDoctorId(doctorId);
    }

    public List<MedicalRecordPO> searchMedicalRecords(Long patientId, Long doctorId, Long departmentId, Integer status, String keywords) {
        return medicalRecordMapper.search(patientId, doctorId, departmentId, status, keywords);
    }
}
