package br.com.uniacademic.msusuario.controller.dto.role;

import io.jsonwebtoken.lang.Assert;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RoleRequestTest {

    @Test
    public void TestDeRoleRoleRequest(){

        String nome = "pedro";

        RoleRequest request = new RoleRequest(nome);

        assertEquals("pedro" ,request.nome());
    }
}
