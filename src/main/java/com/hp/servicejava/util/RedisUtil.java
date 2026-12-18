package com.hp.servicejava.util;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

/** Common Redis operations for string values, hashes, counters and key expiration. */
@Component
public class RedisUtil {
    private final StringRedisTemplate redis;

    public RedisUtil(StringRedisTemplate redis) {
        this.redis = redis;
    }

    public void set(String key, String value) {
        redis.opsForValue().set(key, value);
    }

    public void set(String key, String value, Duration ttl) {
        redis.opsForValue().set(key, value, ttl);
    }

    public String get(String key) {
        return redis.opsForValue().get(key);
    }

    public Boolean setIfAbsent(String key, String value, Duration ttl) {
        return redis.opsForValue().setIfAbsent(key, value, ttl);
    }

    public Long increment(String key) {
        return redis.opsForValue().increment(key);
    }

    public void hashSet(String key, String field, String value) {
        redis.opsForHash().put(key, field, value);
    }

    public String hashGet(String key, String field) {
        Object value = redis.opsForHash().get(key, field);
        return value == null ? null : value.toString();
    }

    public Boolean hasKey(String key) {
        return redis.hasKey(key);
    }

    public Boolean delete(String key) {
        return redis.delete(key);
    }

    public Boolean expire(String key, Duration ttl) {
        return redis.expire(key, ttl);
    }

    public Long getExpireSeconds(String key) {
        return redis.getExpire(key, TimeUnit.SECONDS);
    }
}
