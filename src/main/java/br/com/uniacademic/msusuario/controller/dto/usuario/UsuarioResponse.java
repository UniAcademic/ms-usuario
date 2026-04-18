package br.com.uniacademic.msusuario.controller.dto.usuario;

import br.com.uniacademic.msusuario.model.Usuario;

public record UsuarioResponse(
        String id,
        String matricula,
        String email,
        String celular,
        String nome
) {

    public static UsuarioResponse with(final Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getMatricula(),
                usuario.getEmail(),
                usuario.getCelular(),
                usuario.getNome()
        );
    }
}