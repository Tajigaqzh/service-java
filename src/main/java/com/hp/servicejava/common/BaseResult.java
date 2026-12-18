package com.hp.servicejava.common;

public record BaseResult<T>(int code, String message, T data, Pagination pagination) {
    public static <T> BaseResult<T> success(T data) {
        return new BaseResult<>(0, "success", data, null);
    }

    public static <T> BaseResult<T> success(T data, Pagination pagination) {
        return new BaseResult<>(0, "success", data, pagination);
    }

    public static <T> BaseResult<T> failure(int code, String message) {
        return new BaseResult<>(code, message, null, null);
    }
}
