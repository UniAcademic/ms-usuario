package br.com.uniacademic.msusuario.controller.dto.role;

import br.com.uniacademic.msusuario.model.Role;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RoleResponseTest {


    @Test
    public void testeDeRoleResponseTest(){
        RoleResponse response = new RoleResponse("1", "ADMIN", "desc", Set.of());

        assertEquals("1", response.id());
        assertEquals("ADMIN", response.role());
        assertEquals("desc", response.descricao());
    }


    @Test
    void deveConverterRoleParaRoleResponse(){
        Role role = new Role("1", "ADMIN", "desc");

        RoleResponse response = RoleResponse.with(role);


        assertEquals("1", response.id());
        assertEquals("ADMIN", response.role());
        assertEquals("desc", response.descricao());
    }
}
