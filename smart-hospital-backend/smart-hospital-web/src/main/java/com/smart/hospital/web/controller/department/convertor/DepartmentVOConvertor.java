package com.smart.hospital.web.controller.department.convertor;

import com.smart.hospital.dao.hospital.pojo.DepartmentPO;
import com.smart.hospital.web.controller.department.vo.DepartmentReqVO;
import com.smart.hospital.web.controller.department.vo.DepartmentVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DepartmentVOConvertor {

    DepartmentVOConvertor INSTANCE = Mappers.getMapper(DepartmentVOConvertor.class);

    DepartmentPO reqToPO(DepartmentReqVO vo);

    DepartmentVO toVO(DepartmentPO po);

    List<DepartmentVO> toVOS(List<DepartmentPO> pos);
}
