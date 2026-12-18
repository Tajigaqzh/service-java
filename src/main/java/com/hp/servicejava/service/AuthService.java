package com.hp.servicejava.service;

import com.hp.servicejava.dto.RegisterReq;
import com.hp.servicejava.dto.RegisterResp;
import com.hp.servicejava.dto.LoginReq;
import com.hp.servicejava.dto.LoginResp;
import com.hp.servicejava.entity.SysUser;
import com.hp.servicejava.mapper.SysUserMapper;
import com.hp.servicejava.mapper.SysRoleMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final SysUserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;
    private final SysRoleMapper roleMapper;

    public AuthService(SysUserMapper userMapper, PasswordEncoder passwordEncoder, TokenService tokenService, SysRoleMapper roleMapper) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
        this.roleMapper = roleMapper;
    }

    @Transactional
    public RegisterResp register(RegisterReq request) {
        if (request.phone() != null && !request.phone().isBlank() && userMapper.selectByPhone(request.phone()) != null)
            throw new IllegalArgumentException("手机号已注册");
        SysUser user = SysUser.builder().username(request.username()).passwordHash(passwordEncoder.encode(request.password())).nickname(request.nickname()).phone(request.phone()).email(request.email()).status(1).deleted(0).build();
        userMapper.insert(user);
        return new RegisterResp(user.getId().toString(), user.getUsername(), user.getNickname(), user.getPhone(), user.getEmail());
    }

    public LoginResp login(LoginReq request) {
        SysUser user = userMapper.selectActiveByPhone(request.phone());
        if (user == null || !passwordEncoder.matches(request.password(), user.getPasswordHash()))
            throw new IllegalArgumentException("手机号或密码错误");
        return tokenService.issue(user, roleMapper.selectActiveRoleCodeByUserId(user.getId()));
    }

    public LoginResp refresh(String refreshToken) {
        Long userId = tokenService.getRefreshUserId(refreshToken);
        if (userId == null) throw new IllegalArgumentException("Refresh token 无效或已过期");
        SysUser user = userMapper.selectById(userId);
        if (user == null || user.getDeleted() == null || user.getDeleted() != 0
                || user.getStatus() == null || user.getStatus() != 1)
            throw new IllegalArgumentException("用户不可用");
        tokenService.revokeRefresh(refreshToken);
        return tokenService.issue(user, roleMapper.selectActiveRoleCodeByUserId(user.getId()));
    }
}
