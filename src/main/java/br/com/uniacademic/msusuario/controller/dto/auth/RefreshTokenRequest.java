package br.com.uniacademic.msusuario.controller.dto.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public record RefreshTokenRequest(

        @JsonProperty("refresh_token")
        @NotBlank(message = "Refresh token não pode estar em branco.")
        String refreshToken
) {}