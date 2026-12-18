package com.hp.servicejava.dto;

import jakarta.validation.constraints.NotBlank;

public record RefreshTokenReq(@NotBlank String refreshToken) {
}
