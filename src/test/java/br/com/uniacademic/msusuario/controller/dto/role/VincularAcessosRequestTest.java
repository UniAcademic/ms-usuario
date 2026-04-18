package br.com.uniacademic.msusuario.controller.dto.role;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VincularAcessosRequestTest {


    @Test
    void TestDeVincularAcessosRequest(){
        List<String> acessos = List.of("Read", "White","DELETE");

        VincularAcessosRequest  request =  new VincularAcessosRequest(acessos);

        assertEquals(acessos, request.acessos());


    }
}
