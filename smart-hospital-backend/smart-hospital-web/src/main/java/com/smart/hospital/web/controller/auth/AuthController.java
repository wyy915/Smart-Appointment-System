package com.smart.hospital.web.controller.auth;

import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.common.result.PageResult;
import com.smart.hospital.dao.system.pojo.SysUserPO;
import com.smart.hospital.service.auth.AuthService;
import com.smart.hospital.service.system.SystemRoleService;
import com.smart.hospital.web.anotations.LoginRequired;
import com.smart.hospital.web.controller.auth.convertor.AuthVOConvertor;
import com.smart.hospital.web.controller.auth.vo.ChangePasswordReqVO;
import com.smart.hospital.web.controller.auth.vo.CurrentUserVO;
import com.smart.hospital.web.controller.auth.vo.LoginReqVO;
import com.smart.hospital.web.constant.LoginConstant;
import com.smart.hospital.web.interceptor.HospitalUserRequestContextInterceptor;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("auth")
@Api(tags = "医院系统认证接口")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private SystemRoleService systemRoleService;

    @PostMapping("login")
    @ApiOperation("登录")
    public CommonResponse<CurrentUserVO> login(@RequestBody @ApiParam("登录入参") LoginReqVO reqVO,
                                               HttpServletResponse response) {
        String token = authService.login(reqVO.getUsername(), reqVO.getPassword());
        addCookie(response, token, 30 * 24 * 3600, "");
        SysUserPO userPO = authService.getCurrentUserInfo();
        return CommonResponse.buildSuccess(buildCurrentUserVO(userPO));
    }

    @PostMapping("logout")
    @ApiOperation("退出登录")
    @LoginRequired
    public CommonResponse<Boolean> logout(HttpServletRequest request, HttpServletResponse response) {
        String token = HospitalUserRequestContextInterceptor.parseToken(request.getCookies());
        Boolean result = authService.logout(token);
        addCookie(response, null, 0, "");
        return CommonResponse.buildSuccess(result);
    }

    @GetMapping("current-user")
    @ApiOperation("获取当前用户信息")
    @LoginRequired
    public CommonResponse<CurrentUserVO> getCurrentUser() {
        SysUserPO userPO = authService.getCurrentUserInfo();
        return CommonResponse.buildSuccess(buildCurrentUserVO(userPO));
    }

    @PostMapping("change-password")
    @ApiOperation("修改密码")
    @LoginRequired
    public CommonResponse<Boolean> changePassword(@RequestBody @ApiParam("修改密码入参") ChangePasswordReqVO reqVO) {
        return CommonResponse.buildSuccess(authService.changePassword(reqVO.getOldPassword(), reqVO.getNewPassword()));
    }

    @GetMapping("user-list")
    @ApiOperation("用户列表")
    public CommonResponse<PageResult<CurrentUserVO>> queryUserList(@RequestParam(value = "keywords", required = false) String keywords,
                                                                   @RequestParam(value = "status", required = false) Integer status,
                                                                   @RequestParam(value = "userType", required = false) Integer userType,
                                                                   @RequestParam(value = "pageNo", required = false) Integer pageNo,
                                                                   @RequestParam(value = "pageSize", required = false) Integer pageSize) {
        PageResult<SysUserPO> pageResult = authService.queryUserList(keywords, status, userType, pageNo, pageSize);
        List<CurrentUserVO> result = pageResult.getResult().stream()
                .map(this::buildCurrentUserVO)
                .collect(Collectors.toList());
        return CommonResponse.buildSuccess(PageResult.buildByResult(pageResult.getTotalSize(), pageResult.getPageSize(), pageResult.getPageNumber(), result));
    }

    private CurrentUserVO buildCurrentUserVO(SysUserPO userPO) {
        CurrentUserVO currentUserVO = AuthVOConvertor.INSTANCE.toVO(userPO);
        currentUserVO.setRoleCodes(systemRoleService.getRolesByUserId(userPO.getId()).stream()
                .map(role -> role.getRoleCode())
                .collect(Collectors.toList()));
        return currentUserVO;
    }

    private static void addCookie(HttpServletResponse response, String value, int maxAge, String domain) {
        Cookie cookie = new Cookie(LoginConstant.COOKIE_NAME, value);
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setMaxAge(maxAge);
        if (StringUtils.isNotBlank(domain)) {
            cookie.setDomain(domain);
        }
        response.addCookie(cookie);
    }
}
