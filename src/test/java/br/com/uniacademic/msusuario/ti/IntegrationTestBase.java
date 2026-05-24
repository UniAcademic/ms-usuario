package br.com.uniacademic.msusuario.ti;

import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoAtualizRequest;
import br.com.uniacademic.msusuario.controller.dto.acesso.CreateAcessoRequest;
import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginRequest;
import br.com.uniacademic.msusuario.controller.dto.auth.RefreshTokenRequest;
import br.com.uniacademic.msusuario.controller.dto.role.AtualizarRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.CreateRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.RoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.VincularDesvincularAcessosRequest;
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

import java.util.List;
import java.util.Set;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public abstract class IntegrationTestBase {

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected ObjectMapper objectMapper;

    protected String autenticar(final String matricula) throws Exception {
        MvcResult result = this.mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(buildAuthLoginRequest(matricula, "Senha@123"))))
                .andExpect(status().isOk())
                .andReturn();

        String response = result.getResponse().getContentAsString();

        JsonNode jsonNode = this.objectMapper.readTree(response);

        return jsonNode.get("access_token").asText();
    }

    protected String autenticarEPegarRefreshToken(final String matricula) throws Exception {
        MvcResult result = this.mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(buildAuthLoginRequest(matricula, "Senha@123"))))
                .andExpect(status().isOk())
                .andReturn();

        String response = result.getResponse().getContentAsString();

        JsonNode jsonNode = this.objectMapper.readTree(response);

        return jsonNode.get("refresh_token").asText();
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

    protected CreateAcessoRequest buildCreateAcessoRequest(final String acesso, final String descricao) {
        return new CreateAcessoRequest(acesso, descricao);
    }

    protected AcessoAtualizRequest buildAcessoAtualizRequest(final String acesso, final String descricao) {
        return new AcessoAtualizRequest(acesso, descricao);
    }

    protected CreateRoleRequest buildCreateRoleRequest(final String role, final String descricao) {
        return new CreateRoleRequest(role, descricao);
    }

    protected AtualizarRoleRequest buildAtualizarRoleRequest(final String role, final String descricao) {
        return new AtualizarRoleRequest(role, descricao);
    }

    protected AtualizarUsuarioRequest buildAtualizarUsuarioRequest(final String email, final String celular, final String nome) {
        return new AtualizarUsuarioRequest(email, celular, nome);
    }

    protected AuthLoginRequest buildAuthLoginRequest(final String matricula, final String senha) {
        return new AuthLoginRequest(matricula, senha);
    }

    protected RefreshTokenRequest buildRefreshTokenRequest(final String refreshToken) {
        return new RefreshTokenRequest(refreshToken);
    }

    protected VincularDesvincularAcessosRequest buildVincularAcessosRequest(final String role) {
        return new VincularDesvincularAcessosRequest(List.of(role));
    }
}