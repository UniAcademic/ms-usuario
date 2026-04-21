package br.com.uniacademic.msusuario.ti;

import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginRequest;
import br.com.uniacademic.msusuario.controller.dto.role.RoleRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.AtualizarUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.CreateUsuarioRequest;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.Set;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public abstract class IntegrationTestBase {

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected ObjectMapper objectMapper;

    protected String autenticar(String matricula) throws Exception {
        MvcResult result = this.mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(buildAuthLoginRequest(matricula, "Senha@123"))))
                .andExpect(status().isOk())
                .andReturn();

        String response = result.getResponse().getContentAsString();

        JsonNode jsonNode = this.objectMapper.readTree(response);

        return jsonNode.get("access_token").asText();
    }

    protected CreateUsuarioRequest buildCreateUsuarioRequest(String email, String celular, String nome, TipoUsuario tipoUsuario, String role) {
        return new CreateUsuarioRequest(
                "Senha@123",
                email,
                celular,
                nome,
                tipoUsuario,
                Set.of(new RoleRequest(role))
        );
    }

    protected AtualizarUsuarioRequest buildAtualizarUsuarioRequest(String email, String celular, String nome) {
        return new AtualizarUsuarioRequest(email, celular, nome);
    }

    protected AuthLoginRequest buildAuthLoginRequest(final String matricula, final String senha) {
        return new AuthLoginRequest(matricula, senha);
    }
}