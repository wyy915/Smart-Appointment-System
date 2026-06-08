package com.smart.hospital.web.controller.auth.convertor;

import com.smart.hospital.dao.system.pojo.SysUserPO;
import com.smart.hospital.web.controller.auth.vo.CurrentUserVO;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T18:06:53+0800",
    comments = "version: 1.4.2.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class AuthVOConvertorImpl implements AuthVOConvertor {

    @Override
    public CurrentUserVO toVO(SysUserPO po) {
        if ( po == null ) {
            return null;
        }

        CurrentUserVO currentUserVO = new CurrentUserVO();

        currentUserVO.setId( po.getId() );
        currentUserVO.setUsername( po.getUsername() );
        currentUserVO.setRealName( po.getRealName() );
        currentUserVO.setPhone( po.getPhone() );
        currentUserVO.setEmail( po.getEmail() );
        currentUserVO.setUserType( po.getUserType() );
        currentUserVO.setStatus( po.getStatus() );
        currentUserVO.setLastLoginTime( po.getLastLoginTime() );

        return currentUserVO;
    }
}
