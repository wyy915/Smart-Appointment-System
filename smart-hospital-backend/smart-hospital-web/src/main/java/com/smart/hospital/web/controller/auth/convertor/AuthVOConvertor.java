package com.smart.hospital.web.controller.auth.convertor;

import com.smart.hospital.dao.system.pojo.SysUserPO;
import com.smart.hospital.web.controller.auth.vo.CurrentUserVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthVOConvertor {

    AuthVOConvertor INSTANCE = Mappers.getMapper(AuthVOConvertor.class);

    CurrentUserVO toVO(SysUserPO po);
}
