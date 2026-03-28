package br.com.uniacademic.msusuario.controller.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

public record AuthLoginResponse(
        String matricula,
        Boolean authenticated,
        Instant created,
        Instant expiration,
        @JsonProperty("access_token") String accessToken
) {
}
