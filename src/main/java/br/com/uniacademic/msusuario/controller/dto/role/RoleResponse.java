package br.com.uniacademic.msusuario.controller.dto.role;

import br.com.uniacademic.msusuario.model.Role;

public record RoleResponse(
        String id,
        String role,
        String descricao
) {
    public static RoleResponse with(Role role) {
        return new RoleResponse(
                role.getId(),
                role.getRole(),
                role.getDescricao()
        );
    }
}
