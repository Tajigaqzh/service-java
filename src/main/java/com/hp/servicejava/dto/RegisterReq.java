package com.hp.servicejava.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterReq(
        @NotBlank @Size(max = 64) String username,
        @NotBlank @Size(min = 6, max = 72) String password,
        @Size(max = 64) String nickname,
        @Pattern(regexp = "^$|^1[3-9]\\d{9}$", message = "手机号格式不正确") String phone,
        @Size(max = 128) String email
) {}
