package br.com.uniacademic.msusuario.controller.dto.role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateRoleRequest(

        @NotBlank(message = "Role não pode estar em branco.")
        @Size(min = 1, max = 50, message = "Role deve ter no máximo 50 caracteres.")
        String role,

        @NotBlank(message = "Descrição não pode estar em branco.")
        @Size(min = 1, max = 500, message = "Descrição deve ter no máximo 500 caracteres.")
        String descricao
) {
}
