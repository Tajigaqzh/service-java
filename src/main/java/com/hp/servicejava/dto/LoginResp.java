package com.hp.servicejava.dto;

public record LoginResp(
        String id,
        String username,
        String nickname,
        String avatarUrl,
        Integer gender,
        String phone,
        String email,
        String role,
        String token,
        long tokenExpiresIn,
        String refreshToken,
        long refreshTokenExpiresIn
) {}
