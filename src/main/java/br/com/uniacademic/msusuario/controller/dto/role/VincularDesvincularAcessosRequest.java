package br.com.uniacademic.msusuario.controller.dto.role;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record VincularDesvincularAcessosRequest(

        @NotNull(message = "Lista de acessos não pode ser null.")
        List<String> acessos
) {
}
