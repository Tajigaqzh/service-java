package com.hp.servicejava.service;

import com.hp.servicejava.dto.LoginResp;
import com.hp.servicejava.entity.SysUser;
import com.hp.servicejava.util.RedisUtil;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Duration;
import java.util.Base64;

@Service
public class TokenService {
    public static final Duration ACCESS_TTL = Duration.ofHours(12);
    public static final Duration REFRESH_TTL = Duration.ofDays(7);
    private static final String ACCESS_PREFIX = "auth:access:";
    private static final String REFRESH_PREFIX = "auth:refresh:";
    private static final SecureRandom RANDOM = new SecureRandom();

    private final RedisUtil redis;

    public TokenService(RedisUtil redis) {
        this.redis = redis;
    }

    public LoginResp issue(SysUser user, String role) {
        String accessToken = newToken();
        String refreshToken = newToken();
        redis.set(ACCESS_PREFIX + accessToken, user.getId().toString(), ACCESS_TTL);
        redis.set(REFRESH_PREFIX + refreshToken, user.getId().toString(), REFRESH_TTL);
        return new LoginResp(user.getId().toString(), user.getUsername(), user.getNickname(), user.getAvatarUrl(), user.getGender(), user.getPhone(), user.getEmail(), role, accessToken, ACCESS_TTL.toSeconds(), refreshToken, REFRESH_TTL.toSeconds());
    }

    public Long getAccessUserId(String token) {
        return parseUserId(redis.get(ACCESS_PREFIX + token));
    }

    public Long getRefreshUserId(String token) {
        return parseUserId(redis.get(REFRESH_PREFIX + token));
    }

    public void revokeAccess(String token) {
        redis.delete(ACCESS_PREFIX + token);
    }

    public void revokeRefresh(String token) {
        redis.delete(REFRESH_PREFIX + token);
    }

    private static Long parseUserId(String value) {
        if (value == null) return null;
        try {
            return Long.valueOf(value);
        } catch (NumberFormatException ignored) {
            return null;
        }
    }

    private static String newToken() {
        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
