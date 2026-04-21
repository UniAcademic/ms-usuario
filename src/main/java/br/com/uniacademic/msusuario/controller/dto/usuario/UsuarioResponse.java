package br.com.uniacademic.msusuario.controller.dto.usuario;

import br.com.uniacademic.msusuario.controller.dto.role.RoleAcessoResponse;
import br.com.uniacademic.msusuario.controller.dto.role.RoleResponse;
import br.com.uniacademic.msusuario.model.Usuario;

import java.util.Set;
import java.util.stream.Collectors;

public record UsuarioResponse(
        String id,
        String matricula,
        String email,
        String celular,
        String nome,
        Set<RoleAcessoResponse> roles

) {

    public static UsuarioResponse with(final Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getMatricula(),
                usuario.getEmail(),
                usuario.getCelular(),
                usuario.getNome(),
                usuario.getRoles()
                        .stream()
                        .map(RoleAcessoResponse::with)
                        .collect(Collectors.toSet())
        );
    }
}