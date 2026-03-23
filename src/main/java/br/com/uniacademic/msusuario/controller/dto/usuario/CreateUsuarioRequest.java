package br.com.uniacademic.msusuario.controller.dto.usuario;

import br.com.uniacademic.msusuario.controller.dto.role.RoleRequest;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Set;

public record CreateUsuarioRequest(
        String matricula,
        String senha,
        String email,
        String celular,
        String nome,
        @JsonProperty("tipo_usuario") TipoUsuario tipoUsuario,
        Set <RoleRequest> roles
) {
}
