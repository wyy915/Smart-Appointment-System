package com.smart.hospital.service.hospital;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.hospital.mapper.DepartmentMapper;
import com.smart.hospital.dao.hospital.pojo.DepartmentPO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 科室管理服务。
 */
@Service
public class DepartmentService {

    @Autowired
    private DepartmentMapper departmentMapper;

    public DepartmentPO createDepartment(DepartmentPO departmentPO) {
        CheckUtil.Biz.INSTANCE
                .noNull(departmentPO, "科室信息不能为空")
                .strNotBlank(departmentPO.getDeptCode(), "科室编码不能为空")
                .strNotBlank(departmentPO.getDeptName(), "科室名称不能为空");

        CheckUtil.Biz.INSTANCE.isTrue(departmentMapper.selectOneByDeptCode(departmentPO.getDeptCode()) == null, "科室编码已存在");
        if (departmentPO.getStatus() == null) {
            departmentPO.setStatus(1);
        }
        if (departmentPO.getSortNum() == null) {
            departmentPO.setSortNum(0);
        }
        departmentMapper.insertSelective(departmentPO);
        return departmentPO;
    }

    public DepartmentPO updateDepartment(DepartmentPO departmentPO) {
        CheckUtil.Biz.INSTANCE
                .noNull(departmentPO, "科室信息不能为空")
                .noNull(departmentPO.getId(), "科室ID不能为空");

        DepartmentPO existPO = departmentMapper.selectOneById(departmentPO.getId());
        CheckUtil.Biz.INSTANCE.noNull(existPO, "科室不存在");
        if (StringUtils.isNotBlank(departmentPO.getDeptCode()) && !departmentPO.getDeptCode().equals(existPO.getDeptCode())) {
            CheckUtil.Biz.INSTANCE.isTrue(departmentMapper.selectOneByDeptCode(departmentPO.getDeptCode()) == null, "科室编码已存在");
        }
        departmentMapper.updateSelective(departmentPO);
        return departmentMapper.selectOneById(departmentPO.getId());
    }

    public DepartmentPO getDepartmentDetail(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "科室ID不能为空");
        DepartmentPO departmentPO = departmentMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(departmentPO, "科室不存在");
        return departmentPO;
    }

    public PageResult<DepartmentPO> queryDepartmentList(String keywords, Integer status, Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<DepartmentPO> result = departmentMapper.search(keywords, status, offset, currentPageSize);
        int total = departmentMapper.searchCount(keywords, status);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    public Boolean disableDepartment(Long id) {
        CheckUtil.Biz.INSTANCE.noNull(id, "科室ID不能为空");
        DepartmentPO existPO = departmentMapper.selectOneById(id);
        CheckUtil.Biz.INSTANCE.noNull(existPO, "科室不存在");
        DepartmentPO updatePO = new DepartmentPO();
        updatePO.setId(id);
        updatePO.setStatus(0);
        departmentMapper.updateSelective(updatePO);
        return Boolean.TRUE;
    }

    public List<DepartmentPO> getEnabledDepartments() {
        return departmentMapper.selectAllByStatus(1);
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }
}
