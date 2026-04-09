package br.com.uniacademic.msusuario.controller.dto.auth;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RefreshTokenResponseTest {

    @Test
    public void deveCriarRefreshTokenResponseCorretamente(){
        String accessToken = "abc123";
        String refreshToken = "abc123";

        RefreshTokenResponse request = new RefreshTokenResponse(accessToken,refreshToken);
        assertEquals("abc123", request.accessToken());
        assertEquals("abc123", request.refreshToken());
    }
}
