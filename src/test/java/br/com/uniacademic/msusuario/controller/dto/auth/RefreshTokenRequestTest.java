package br.com.uniacademic.msusuario.controller.dto.auth;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RefreshTokenRequestTest  {


    @Test
    public void deveCriarRefreshTokenRequestCorretamente(){

        String token = "abc123";

        RefreshTokenRequest request = new RefreshTokenRequest(token);

        assertEquals("abc123", request.refreshToken());

    }

}
