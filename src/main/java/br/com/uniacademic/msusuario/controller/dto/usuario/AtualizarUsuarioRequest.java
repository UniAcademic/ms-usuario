package br.com.uniacademic.msusuario.controller.dto.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record AtualizarUsuarioRequest(

        @Email(message = "Email inválido.")
        @Size(max = 254, message = "Email deve conter no máximo 254 caracteres.")
        String email,

        @Size(min = 11, max = 11, message = "Celular deve conter 11 caracteres.")
        String celular,

        @Size(max = 254, message = "Nome deve conter no máximo 254 caracteres.")
        String nome
) {
}