package com.life.bank.palm.web.controller.auth.convertor;

import com.life.bank.palm.dao.system.pojo.SysUserPO;
import com.life.bank.palm.web.controller.auth.vo.CurrentUserVO;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-06T13:33:38+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_471 (Oracle Corporation)"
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
