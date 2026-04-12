package br.com.uniacademic.msusuario.controller.dto;

import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AuthLoginRequestTest {


    @Test
    void testeDeAuthLoginRequest(){

        String matricula = "123123";
        String senha = "123";

        AuthLoginRequest request = new AuthLoginRequest(matricula,senha);

        assertEquals(matricula,request.matricula());
        assertEquals(senha,request.senha());

    }
}
