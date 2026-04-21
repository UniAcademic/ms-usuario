package br.com.uniacademic.msusuario.controller.dto.role;

import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoResponse;
import br.com.uniacademic.msusuario.model.Role;
import java.util.Set;
import java.util.stream.Collectors;


public record RoleResponse(
        String id,
        String role,
        String descricao,
        Set<AcessoResponse> acesso
) {
    public static RoleResponse with(Role role) {
        return new RoleResponse(
                role.getId(),
                role.getRole(),
                role.getDescricao(),
                role.getAcessos().
                        stream()
                        .map(AcessoResponse::with)
                        .collect(Collectors.toSet())
        );
    }
}
