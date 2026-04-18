package br.com.uniacademic.msusuario.controller.dto.acesso;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateAcessoRequest(

        @NotBlank(message = "Acesso não pode estar em branco.")
        @Size(min = 1, max = 50, message = "Acesso deve ter no máximo 50 caracteres.")
        String acesso,

        @NotBlank(message = "Descrição não pode estar em branco.")
        @Size(min = 1, max = 500, message = "Descrição deve ter no máximo 500 caracteres.")
        String descricao
) {
}
