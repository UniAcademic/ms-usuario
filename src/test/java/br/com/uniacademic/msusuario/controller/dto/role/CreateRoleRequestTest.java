package br.com.uniacademic.msusuario.controller.dto.role;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CreateRoleRequestTest {

    @Test
    public void testeDeRoleCreateRoleRequest(){
        String role = "ADMIM";
        String descricao = "aqui tem uma descricao";

        CreateRoleRequest request = new CreateRoleRequest(role,descricao);
        assertEquals("ADMIM",request.role());
        assertEquals("aqui tem uma descricao",request.descricao());

    }
}
