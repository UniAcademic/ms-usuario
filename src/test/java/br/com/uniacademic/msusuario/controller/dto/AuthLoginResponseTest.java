package br.com.uniacademic.msusuario.controller.dto;

import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AuthLoginResponseTest {

    @Test
    void testeDeAuthLoginResponse(){

        String accessTokem = "123123123123";
        String refreshToken = "12231231231231231";

        AuthLoginResponse response = new AuthLoginResponse(accessTokem,refreshToken);

        assertEquals(accessTokem, response.accessToken());
        assertEquals(refreshToken, response.refreshToken());

    }
}
