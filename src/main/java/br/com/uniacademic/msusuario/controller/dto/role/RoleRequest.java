package br.com.uniacademic.msusuario.controller.dto.role;

import jakarta.validation.constraints.NotBlank;

public record RoleRequest (

        @NotBlank(message = "Role não pode estar em branco.")
        String role
){
}
