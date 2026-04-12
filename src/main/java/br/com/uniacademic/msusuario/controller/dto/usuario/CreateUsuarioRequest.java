package br.com.uniacademic.msusuario.controller.dto.usuario;

import br.com.uniacademic.msusuario.controller.dto.role.RoleRequest;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record CreateUsuarioRequest(

        @NotBlank(message = "Senha não pode estar em branco.")
        String senha,

        @NotBlank(message = "Email não pode estar em branco.")
        @Email(message = "Email inválido.")
        @Size(max = 254, message = "Email deve conter no máximo 254 caracteres.")
        String email,

        @Size(min = 11, max = 11, message = "Celular deve conter 11 caracteres.")
        String celular,

        @NotBlank(message = "Nome não pode estar em branco.")
        @Size(max = 254, message = "Nome deve conter no máximo 254 caracteres.")
        String nome,

        @JsonProperty("tipo_usuario")
        @NotNull(message = "Tipo de usuário não pode ser null.")
        TipoUsuario tipoUsuario,

        @NotNull(message = "Roles não pode ser null.")
        @Valid
        Set <RoleRequest> roles
) {
}
