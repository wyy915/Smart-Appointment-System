package com.smart.hospital.web.controller.department.convertor;

import com.smart.hospital.dao.hospital.pojo.DepartmentPO;
import com.smart.hospital.web.controller.department.vo.DepartmentReqVO;
import com.smart.hospital.web.controller.department.vo.DepartmentVO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T18:06:53+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class DepartmentVOConvertorImpl implements DepartmentVOConvertor {

    @Override
    public DepartmentPO reqToPO(DepartmentReqVO vo) {
        if ( vo == null ) {
            return null;
        }

        DepartmentPO departmentPO = new DepartmentPO();

        departmentPO.setId( vo.getId() );
        departmentPO.setDeptCode( vo.getDeptCode() );
        departmentPO.setDeptName( vo.getDeptName() );
        departmentPO.setDeptType( vo.getDeptType() );
        departmentPO.setPhone( vo.getPhone() );
        departmentPO.setLocation( vo.getLocation() );
        departmentPO.setDescription( vo.getDescription() );
        departmentPO.setStatus( vo.getStatus() );
        departmentPO.setSortNum( vo.getSortNum() );

        return departmentPO;
    }

    @Override
    public DepartmentVO toVO(DepartmentPO po) {
        if ( po == null ) {
            return null;
        }

        DepartmentVO departmentVO = new DepartmentVO();

        departmentVO.setId( po.getId() );
        departmentVO.setDeptCode( po.getDeptCode() );
        departmentVO.setDeptName( po.getDeptName() );
        departmentVO.setDeptType( po.getDeptType() );
        departmentVO.setPhone( po.getPhone() );
        departmentVO.setLocation( po.getLocation() );
        departmentVO.setDescription( po.getDescription() );
        departmentVO.setStatus( po.getStatus() );
        departmentVO.setSortNum( po.getSortNum() );
        departmentVO.setCreateTime( po.getCreateTime() );
        departmentVO.setUpdateTime( po.getUpdateTime() );

        return departmentVO;
    }

    @Override
    public List<DepartmentVO> toVOS(List<DepartmentPO> pos) {
        if ( pos == null ) {
            return null;
        }

        List<DepartmentVO> list = new ArrayList<DepartmentVO>( pos.size() );
        for ( DepartmentPO departmentPO : pos ) {
            list.add( toVO( departmentPO ) );
        }

        return list;
    }
}
