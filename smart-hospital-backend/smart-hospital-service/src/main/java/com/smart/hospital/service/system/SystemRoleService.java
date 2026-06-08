package com.smart.hospital.service.system;

import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.system.mapper.SysRoleMapper;
import com.smart.hospital.dao.system.mapper.SysUserRoleMapper;
import com.smart.hospital.dao.system.pojo.SysRolePO;
import com.smart.hospital.dao.system.pojo.SysUserRolePO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 系统角色服务。
 */
@Service
public class SystemRoleService {

    @Autowired
    private SysRoleMapper sysRoleMapper;

    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;

    public List<SysRolePO> getAllEnabledRoles() {
        return sysRoleMapper.selectAllByStatus(1);
    }

    public List<SysRolePO> getRolesByUserId(Long userId) {
        CheckUtil.Biz.INSTANCE.noNull(userId, "用户不能为空");
        List<SysUserRolePO> relationList = sysUserRoleMapper.selectAllByUserId(userId);
        if (relationList == null || relationList.isEmpty()) {
            return new ArrayList<>();
        }
        List<Long> roleIds = relationList.stream().map(SysUserRolePO::getRoleId).collect(Collectors.toList());
        return sysRoleMapper.selectRoles(roleIds);
    }

    public List<String> getRoleCodesByUserId(Long userId) {
        return getRolesByUserId(userId).stream()
                .map(SysRolePO::getRoleCode)
                .collect(Collectors.toList());
    }

    @Transactional(rollbackFor = Exception.class)
    public Boolean bindUserRoles(Long userId, List<Long> roleIds) {
        CheckUtil.Biz.INSTANCE.noNull(userId, "用户不能为空");
        sysUserRoleMapper.deleteByUserId(userId);
        if (roleIds == null || roleIds.isEmpty()) {
            return Boolean.TRUE;
        }
        for (Long roleId : roleIds) {
            CheckUtil.Biz.INSTANCE.noNull(sysRoleMapper.selectOneById(roleId), "角色不存在");
            SysUserRolePO relationPO = new SysUserRolePO();
            relationPO.setUserId(userId);
            relationPO.setRoleId(roleId);
            sysUserRoleMapper.insertSelective(relationPO);
        }
        return Boolean.TRUE;
    }
}
