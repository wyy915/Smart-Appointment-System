package com.smart.hospital.service.hospital;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.hospital.mapper.DepartmentMapper;
import com.smart.hospital.dao.hospital.mapper.DoctorMapper;
import com.smart.hospital.dao.hospital.pojo.DepartmentPO;
import com.smart.hospital.dao.hospital.pojo.DoctorPO;
import com.smart.hospital.dao.system.mapper.SysUserMapper;
import com.smart.hospital.dao.system.pojo.SysUserPO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 医生档案服务。
 */
@Service
public class DoctorService {

    @Autowired
    private DoctorMapper doctorMapper;

    @Autowired
    private DepartmentMapper departmentMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    public DoctorPO createDoctor(DoctorPO doctorPO) {
        CheckUtil.Biz.INSTANCE
                .noNull(doctorPO, "医生信息不能为空")
                .noNull(doctorPO.getUserId(), "关联用户不能为空")
                .noNull(doctorPO.getDepartmentId(), "科室不能为空")
                .strNotBlank(doctorPO.getDoctorCode(), "医生编码不能为空")
                .strNotBlank(doctorPO.getTitle(), "职称不能为空");

        SysUserPO userPO = sysUserMapper.selectOneById(doctorPO.getUserId());
        DepartmentPO departmentPO = departmentMapper.selectOneById(doctorPO.getDepartmentId());
        CheckUtil.Biz.INSTANCE
                .noNull(userPO, "系统用户不存在")
                .noNull(departmentPO, "科室不存在")
                .isTrue(doctorMapper.selectOneByUserId(doctorPO.getUserId()) == null, "该用户已绑定医生档案")
                .isTrue(doctorMapper.selectOneByDoctorCode(doctorPO.getDoctorCode()) == null, "医生编码已存在");

        if (doctorPO.getStatus() == null) {
            doctorPO.setStatus(1);
        }
        if (doctorPO.getOutpatientStatus() == null) {
            doctorPO.setOutpatientStatus(1);
        }
        doctorMapper.insertSelective(doctorPO);
        return doctorPO;
    }

    public DoctorPO updateDoctor(DoctorPO doctorPO) {
        CheckUtil.Biz.INSTANCE
                .noNull(doctorPO, "医生信息不能为空")
                .noNull(doctorPO.getId(), "医生ID不能为空");

        DoctorPO existPO = doctorMapper.selectOneById(doctorPO.getId());
        CheckUtil.Biz.INSTANCE.noNull(existPO, "医生不存在");

        if (doctorPO.getDepartmentId() != null) {
            CheckUtil.Biz.INSTANCE.noNull(departmentMapper.selectOneById(doctorPO.getDepartmentId()), "科室不存在");
        }

        if (doctorPO.getUserId() != null && !doctorPO.getUserId().equals(existPO.getUserId())) {
            CheckUtil.Biz.INSTANCE
                    .noNull(sysUserMapper.selectOneById(doctorPO.getUserId()), "系统用户不存在")
                    .isTrue(doctorMapper.selectOneByUserId(doctorPO.getUserId()) == null, "该用户已绑定其他医生档案");
        }

        if (StringUtils.isNotBlank(doctorPO.getDoctorCode()) && !doctorPO.getDoctorCode().equals(existPO.getDoctorCode())) {
            CheckUtil.Biz.INSTANCE.isTrue(doctorMapper.selectOneByDoctorCode(doctorPO.getDoctorCode()) == null, "医生编码已存在");
        }

        doctorMapper.updateSelective(doctorPO);
        return doctorMapper.selectOneById(doctorPO.getId());
    }

    public DoctorPO getDoctorDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "医生ID不能为空");
        DoctorPO doctorPO = doctorMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(doctorPO, "医生不存在");
        return doctorPO;
    }

    public PageResult<DoctorPO> queryDoctorList(String keywords, Long departmentId, Integer status, Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<DoctorPO> result = doctorMapper.search(keywords, departmentId, status, offset, currentPageSize);
        int total = doctorMapper.searchCount(keywords, departmentId, status);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    public List<DoctorPO> queryDoctorsByDepartment(Long departmentId) {
        CheckUtil.Biz.INSTANCE.noNull(departmentId, "科室ID不能为空");
        return doctorMapper.selectAllByDepartmentIdAndStatus(departmentId, 1);
    }

    public Boolean disableDoctor(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "医生ID不能为空");
        DoctorPO existPO = doctorMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(existPO, "医生不存在");
        DoctorPO updatePO = new DoctorPO();
        updatePO.setId(id);
        updatePO.setStatus(0);
        updatePO.setOutpatientStatus(0);
        doctorMapper.updateSelective(updatePO);
        return Boolean.TRUE;
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }
}
