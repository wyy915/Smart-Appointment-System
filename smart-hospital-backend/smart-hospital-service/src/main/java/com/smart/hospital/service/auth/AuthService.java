package com.smart.hospital.service.auth;

import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.common.utils.CheckUtil;
import com.smart.hospital.dao.system.mapper.SysUserMapper;
import com.smart.hospital.dao.system.pojo.SysUserPO;
import com.smart.hospital.service.auth.utils.AuthRequestContextUtil;
import org.apache.commons.lang3.RandomStringUtils;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 医院系统登录与用户认证服务。
 */
@Service
public class AuthService {

    private static final String LOGIN_TOKEN_KEY = "hospital.auth.login.token.%s";
    private static final long LOGIN_TOKEN_EXPIRE_DAYS = 30L;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private RedissonClient redissonClient;

    public String login(String username, String password) {
        CheckUtil.Biz.INSTANCE
                .strNotBlank(username, "用户名不能为空")
                .strNotBlank(password, "密码不能为空");

        SysUserPO userPO = sysUserMapper.selectOneByUsername(username);
        CheckUtil.Biz.INSTANCE
                .noNull(userPO, "用户不存在")
                .isTrue(Integer.valueOf(1).equals(userPO.getStatus()), "当前用户已被禁用")
                .isTrue(password.equals(userPO.getPassword()), "密码错误");

        SysUserPO updatePO = new SysUserPO();
        updatePO.setId(userPO.getId());
        updatePO.setLastLoginTime(new Date());
        sysUserMapper.updateSelective(updatePO);
        userPO.setLastLoginTime(updatePO.getLastLoginTime());
        AuthRequestContextUtil.initUser(userPO);
        return restoreLoginToken(userPO);
    }

    public Boolean logout(String token) {
        CheckUtil.Biz.INSTANCE.strNotBlank(token, "登录态不存在");
        invalidateLoginToken(token);
        return Boolean.TRUE;
    }

    public SysUserPO getCurrentUserInfo() {
        Long currentUserId = AuthRequestContextUtil.getCurrentUserId();
        CheckUtil.Biz.INSTANCE.isTrue(currentUserId != null && currentUserId > 0, "未登录");
        SysUserPO userPO = sysUserMapper.selectOneById(currentUserId);
        CheckUtil.Biz.INSTANCE.noNull(userPO, "用户不存在");
        return userPO;
    }

    public Boolean changePassword(String oldPassword, String newPassword) {
        Long userId = AuthRequestContextUtil.getCurrentUserId();
        CheckUtil.Biz.INSTANCE
                .isTrue(userId != null && userId > 0, "未登录")
                .strNotBlank(oldPassword, "旧密码不能为空")
                .strNotBlank(newPassword, "新密码不能为空")
                .isTrue(newPassword.length() >= 8, "新密码长度不能小于8位");

        SysUserPO userPO = sysUserMapper.selectOneById(userId);
        CheckUtil.Biz.INSTANCE
                .noNull(userPO, "用户不存在")
                .isTrue(oldPassword.equals(userPO.getPassword()), "旧密码不正确")
                .isTrue(!newPassword.equals(oldPassword), "新旧密码不能一致");

        SysUserPO updatePO = new SysUserPO();
        updatePO.setId(userId);
        updatePO.setPassword(newPassword);
        sysUserMapper.updateSelective(updatePO);
        return Boolean.TRUE;
    }

    public SysUserPO parseUserByToken(String token) {
        RBucket<Long> tokenCache = redissonClient.getBucket(String.format(LOGIN_TOKEN_KEY, token));
        Long userId = tokenCache.get();
        if (userId == null) {
            return null;
        }
        SysUserPO userPO = sysUserMapper.selectOneById(userId);
        if (userPO == null || !Integer.valueOf(1).equals(userPO.getStatus())) {
            return null;
        }
        tokenCache.expireAsync(LOGIN_TOKEN_EXPIRE_DAYS, TimeUnit.DAYS);
        return userPO;
    }

    public PageResult<SysUserPO> queryUserList(String keywords, Integer status, Integer userType, Integer pageNo, Integer pageSize) {
        int currentPageNo = normalizePageNo(pageNo);
        int currentPageSize = normalizePageSize(pageSize);
        long offset = (long) (currentPageNo - 1) * currentPageSize;
        List<SysUserPO> result = sysUserMapper.search(keywords, status, userType, offset, currentPageSize);
        int total = sysUserMapper.searchCount(keywords, status, userType);
        return PageResult.buildByResult(total, currentPageSize, currentPageNo, result);
    }

    private int normalizePageNo(Integer pageNo) {
        return pageNo == null || pageNo < 1 ? 1 : pageNo;
    }

    private int normalizePageSize(Integer pageSize) {
        return pageSize == null || pageSize < 1 ? 10 : pageSize;
    }

    private String restoreLoginToken(SysUserPO userPO) {
        String token = RandomStringUtils.randomAlphanumeric(32);
        RBucket<Long> tokenCache = redissonClient.getBucket(String.format(LOGIN_TOKEN_KEY, token));
        tokenCache.set(userPO.getId(), LOGIN_TOKEN_EXPIRE_DAYS, TimeUnit.DAYS);
        return token;
    }

    private void invalidateLoginToken(String token) {
        RBucket<Long> tokenCache = redissonClient.getBucket(String.format(LOGIN_TOKEN_KEY, token));
        tokenCache.deleteAsync();
    }
}
