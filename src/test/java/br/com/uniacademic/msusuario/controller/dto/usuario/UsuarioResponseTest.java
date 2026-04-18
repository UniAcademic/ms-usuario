package br.com.uniacademic.msusuario.controller.dto.usuario;

import br.com.uniacademic.msusuario.controller.dto.role.RoleRequest;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UsuarioResponseTest {



    @Test
    void TestDeUsuarioResponse(){

        UsuarioResponse response = new UsuarioResponse("1231","123123","teste@emmia.com","1231132","nome_aqui");


        assertEquals("1231",response.id());
        assertEquals("123123", response.matricula());
        assertEquals("teste@emmia.com", response.email());
        assertEquals("1231132", response.celular());
        assertEquals("nome_aqui", response.nome());
    }


    @Test
    void TestDeUsuarioResponseWith(){

        Usuario usuario = new Usuario("231","123","123","Test@gmail.com","81940028922","nome");

        UsuarioResponse response = UsuarioResponse.with(usuario);


    }

}
