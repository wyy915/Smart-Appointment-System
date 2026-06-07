package com.smart.hospital.web.controller.auth.convertor;

import com.smart.hospital.dao.system.pojo.SysUserPO;
import com.smart.hospital.web.controller.auth.vo.CurrentUserVO;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T14:34:13+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class AuthVOConvertorImpl implements AuthVOConvertor {

    @Override
    public CurrentUserVO toVO(SysUserPO po) {
        if ( po == null ) {
            return null;
        }

        CurrentUserVO currentUserVO = new CurrentUserVO();

        currentUserVO.setEmail( po.getEmail() );
        currentUserVO.setId( po.getId() );
        currentUserVO.setLastLoginTime( po.getLastLoginTime() );
        currentUserVO.setPhone( po.getPhone() );
        currentUserVO.setRealName( po.getRealName() );
        currentUserVO.setStatus( po.getStatus() );
        currentUserVO.setUserType( po.getUserType() );
        currentUserVO.setUsername( po.getUsername() );

        return currentUserVO;
    }
}
