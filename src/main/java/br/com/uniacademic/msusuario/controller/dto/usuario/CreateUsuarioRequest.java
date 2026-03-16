package br.com.uniacademic.msusuario.controller.dto.usuario;

import br.com.uniacademic.msusuario.model.enums.TipoUsuario;

public record CreateUsuarioRequest(
        String matricula,
        String senha,
        String email,
        String celular,
        String nome,
        TipoUsuario tipoUsuario
) {
}
