package br.com.uniacademic.msusuario.controller.dto.role;

import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoResponse;
import br.com.uniacademic.msusuario.model.Role;
import java.util.Set;
import java.util.stream.Collectors;


public record RoleAcessoResponse(
        String id,
        String role,
        String descricao
) {
    public static RoleAcessoResponse with(Role role) {
        return new RoleAcessoResponse(
                role.getId(),
                role.getRole(),
                role.getDescricao()
        );
    }
}
