package br.com.uniacademic.msusuario.controller.dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthLoginRequest(

        @NotBlank(message = "Matrícula não pode estar em branco.")
        @Size(min = 8, max = 8, message = "Matrícula deve conter 8 caracteres.")
        String matricula,

        @NotBlank(message = "Matrícula não pode estar em branco.")
        String senha
) {
}
