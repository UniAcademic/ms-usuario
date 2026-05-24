package br.com.uniacademic.msusuario.controller.dto.role;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VincularDesvincularAcessosRequestTest {


    @Test
    void TestDeVincularAcessosRequest(){
        List<String> acessos = List.of("Read", "White","DELETE");

        VincularDesvincularAcessosRequest request =  new VincularDesvincularAcessosRequest(acessos);

        assertEquals(acessos, request.acessos());


    }
}
