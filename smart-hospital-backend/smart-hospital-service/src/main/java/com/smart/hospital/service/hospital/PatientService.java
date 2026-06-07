package com.smart.hospital.service.hospital;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.hospital.mapper.PatientMapper;
import com.smart.hospital.dao.hospital.pojo.PatientPO;
import com.smart.hospital.dao.system.mapper.SysUserMapper;
import com.smart.hospital.dao.system.pojo.SysUserPO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 患者档案服务。
 */
@Service
public class PatientService {

    @Autowired
    private PatientMapper patientMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    public PatientPO createPatient(PatientPO patientPO) {
        normalizePatientFields(patientPO);
        CheckUtil.Biz.INSTANCE
                .noNull(patientPO, "患者信息不能为空")
                .strNotBlank(patientPO.getPatientNo(), "患者编号不能为空")
                .strNotBlank(patientPO.getPatientName(), "患者姓名不能为空");

        CheckUtil.Biz.INSTANCE.isTrue(patientMapper.selectOneByPatientNo(patientPO.getPatientNo()) == null, "患者编号已存在");
        if (StringUtils.isNotBlank(patientPO.getIdCard())) {
            CheckUtil.Biz.INSTANCE.isTrue(patientMapper.selectOneByIdCard(patientPO.getIdCard()) == null, "身份证号已存在");
        }
        if (patientPO.getUserId() != null) {
            SysUserPO userPO = sysUserMapper.selectOneById(patientPO.getUserId());
            CheckUtil.Biz.INSTANCE
                    .noNull(userPO, "系统用户不存在")
                    .isTrue(patientMapper.selectOneByUserId(patientPO.getUserId()) == null, "该用户已绑定患者档案");
        }
        if (patientPO.getStatus() == null) {
            patientPO.setStatus(1);
        }
        patientMapper.insertSelective(patientPO);
        return patientPO;
    }

    public PatientPO updatePatient(PatientPO patientPO) {
        normalizePatientFields(patientPO);
        CheckUtil.Biz.INSTANCE
                .noNull(patientPO, "患者信息不能为空")
                .noNull(patientPO.getId(), "患者ID不能为空");

        PatientPO existPO = patientMapper.selectOneById(patientPO.getId());
        CheckUtil.Biz.INSTANCE.noNull(existPO, "患者不存在");

        if (StringUtils.isNotBlank(patientPO.getPatientNo()) && !patientPO.getPatientNo().equals(existPO.getPatientNo())) {
            CheckUtil.Biz.INSTANCE.isTrue(patientMapper.selectOneByPatientNo(patientPO.getPatientNo()) == null, "患者编号已存在");
        }
        if (StringUtils.isNotBlank(patientPO.getIdCard()) && !patientPO.getIdCard().equals(existPO.getIdCard())) {
            CheckUtil.Biz.INSTANCE.isTrue(patientMapper.selectOneByIdCard(patientPO.getIdCard()) == null, "身份证号已存在");
        }
        if (patientPO.getUserId() != null && !patientPO.getUserId().equals(existPO.getUserId())) {
            CheckUtil.Biz.INSTANCE
                    .noNull(sysUserMapper.selectOneById(patientPO.getUserId()), "系统用户不存在")
                    .isTrue(patientMapper.selectOneByUserId(patientPO.getUserId()) == null, "该用户已绑定其他患者档案");
        }
        patientMapper.updateSelective(patientPO);
        return patientMapper.selectOneById(patientPO.getId());
    }

    public PatientPO getPatientDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "患者ID不能为空");
        PatientPO patientPO = patientMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(patientPO, "患者不存在");
        return patientPO;
    }

    public PageResult<PatientPO> queryPatientList(String keywords, Integer status, Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<PatientPO> result = patientMapper.search(keywords, status, offset, currentPageSize);
        int total = patientMapper.searchCount(keywords, status);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    public Boolean bindPatientUser(Long patientId, Long userId) {
        CheckUtil.Biz.INSTANCE
                .noNull(patientId, "患者ID不能为空")
                .noNull(userId, "用户ID不能为空");
        PatientPO patientPO = patientMapper.selectOneById(patientId);
        SysUserPO userPO = sysUserMapper.selectOneById(userId);
        CheckUtil.Biz.INSTANCE
                .noNull(patientPO, "患者不存在")
                .noNull(userPO, "系统用户不存在")
                .isTrue(patientMapper.selectOneByUserId(userId) == null, "该用户已绑定其他患者档案");
        PatientPO updatePO = new PatientPO();
        updatePO.setId(patientId);
        updatePO.setUserId(userId);
        patientMapper.updateSelective(updatePO);
        return Boolean.TRUE;
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }

    private void normalizePatientFields(PatientPO patientPO) {
        if (patientPO == null) {
            return;
        }
        patientPO.setPatientNo(trimToNull(patientPO.getPatientNo()));
        patientPO.setPatientName(trimToNull(patientPO.getPatientName()));
        patientPO.setIdCard(trimToNull(patientPO.getIdCard()));
        patientPO.setPhone(trimToNull(patientPO.getPhone()));
        patientPO.setAddress(trimToNull(patientPO.getAddress()));
        patientPO.setBloodType(trimToNull(patientPO.getBloodType()));
        patientPO.setEmergencyContact(trimToNull(patientPO.getEmergencyContact()));
        patientPO.setEmergencyPhone(trimToNull(patientPO.getEmergencyPhone()));
        patientPO.setAllergyHistory(trimToNull(patientPO.getAllergyHistory()));
    }

    private String trimToNull(String value) {
        return StringUtils.isBlank(value) ? null : value.trim();
    }
}
