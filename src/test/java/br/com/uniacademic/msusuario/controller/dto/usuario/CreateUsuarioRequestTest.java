package br.com.uniacademic.msusuario.controller.dto.usuario;

import br.com.uniacademic.msusuario.controller.dto.role.RoleRequest;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class CreateUsuarioRequestTest {


    @Test
    void TestDeCreateUsuarioRequest(){

        TipoUsuario tipoUsuario = TipoUsuario.ALUNO;

        RoleRequest roleRequest = new RoleRequest("ADMIN");


        Set<RoleRequest> roles = Set.of(roleRequest);

        CreateUsuarioRequest request = new CreateUsuarioRequest(
                "123",
                "teste@email.com",
                "88 9898989",
                "Seu nome aqui",
                tipoUsuario,
                roles
        );

        assertEquals("123", request.senha());
        assertEquals("teste@email.com", request.email());
        assertEquals("88 9898989", request.celular());
        assertEquals("Seu nome aqui", request.nome());
        assertEquals(TipoUsuario.ALUNO, request.tipoUsuario());
        assertEquals(roles, request.roles());
    }
}
