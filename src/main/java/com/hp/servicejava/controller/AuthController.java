package com.hp.servicejava.controller;

import com.hp.servicejava.common.BaseResult;
import com.hp.servicejava.dto.RegisterReq;
import com.hp.servicejava.dto.RegisterResp;
import com.hp.servicejava.dto.LoginReq;
import com.hp.servicejava.dto.LoginResp;
import com.hp.servicejava.dto.RefreshTokenReq;
import com.hp.servicejava.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/javaApi/v1/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public BaseResult<RegisterResp> register(@Valid @RequestBody RegisterReq req) {
        return BaseResult.success(authService.register(req));
    }

    @PostMapping("/login")
    public BaseResult<LoginResp> login(@Valid @RequestBody LoginReq req) {
        return BaseResult.success(authService.login(req));
    }

    @PostMapping("/refreshToken")
    public BaseResult<LoginResp> refreshToken(@Valid @RequestBody RefreshTokenReq req) {
        return BaseResult.success(authService.refresh(req.refreshToken()));
    }

}
