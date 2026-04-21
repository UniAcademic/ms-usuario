package br.com.uniacademic.msusuario.ti.controller;

import br.com.uniacademic.msusuario.controller.dto.role.AtualizarRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.CreateRoleRequest;
import br.com.uniacademic.msusuario.ti.IntegrationTest;
import br.com.uniacademic.msusuario.ti.IntegrationTestBase;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;

import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@IntegrationTest
@Sql(
        scripts = {
                "classpath:sql/cleanup.sql",
                "classpath:sql/setup.sql"
        },
        executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
public class RoleControllerIntegrationTest extends IntegrationTestBase {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:17")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void properties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void deveCriarRoleComSucessoERetornar201() throws Exception {
        CreateRoleRequest createRoleRequest = buildCreateRoleRequest(
                "TEST", "Role teste para integração"
        );

        this.mockMvc.perform(post("/api/v1/roles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(createRoleRequest)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", matchesPattern(".*/api/v1/roles/.*")))
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.role").value("TEST"))
                .andExpect(jsonPath("$.descricao").value("Role teste para integração"));
    }

    @Test
    void deveValidarAutorizacaoERetornarForbbiden() throws Exception {
        CreateRoleRequest createRoleRequest = buildCreateRoleRequest(
                "TEST", "Role teste para integração"
        );

        this.mockMvc.perform(post("/api/v1/roles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000002"))
                        .content(this.objectMapper.writeValueAsString(createRoleRequest)))
                .andDo(print())
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(403))
                .andExpect(jsonPath("$.mensagem").value("Acesso proibido"));
    }

    @Test
    void deveAtualizarRoleApenasUmAtributoERetornar200() throws Exception {
        AtualizarRoleRequest atualizarRoleRequest = buildAtualizarRoleRequest(
                null, "Role teste3 para integração"
        );

        this.mockMvc.perform(patch("/api/v1/roles/0f1e2d3c4b5a69788766554433221100")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(atualizarRoleRequest)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.role").value("TESTE2"))
                .andExpect(jsonPath("$.descricao").value("Role teste3 para integração"));
    }

    @Test
    void deveAtualizarRoleComSucessoERetornar200() throws Exception {
        AtualizarRoleRequest atualizarRoleRequest = buildAtualizarRoleRequest(
                "TEST3", "Role teste3 para integração"
        );

        this.mockMvc.perform(patch("/api/v1/roles/0f1e2d3c4b5a69788766554433221100")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(atualizarRoleRequest)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.role").value("TEST3"))
                .andExpect(jsonPath("$.descricao").value("Role teste3 para integração"));
    }

    @Test
    void deveBuscarRolePorIdERetornar200() throws Exception {
        this.mockMvc.perform(get("/api/v1/roles/1a2b3c4d5e6f7a8b9c0d1e2f3a4b5c6d")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.role").value("ALUNO"))
                .andExpect(jsonPath("$.descricao").value("DESCRIÇAO ALEATÓRIA PARA TESTES"));
    }

    @Test
    void deveValidarRoleERetornarRecursoNaoEncontrado() throws Exception {
        this.mockMvc.perform(get("/api/v1/roles/ffeeddccbbaa009988")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Role não encontrada"));
    }

    @Test
    void deveBuscarRolePorRoleERetornar200() throws Exception {
        this.mockMvc.perform(get("/api/v1/roles/role/PROFESSOR")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.role").value("PROFESSOR"))
                .andExpect(jsonPath("$.descricao").value("DESCRIÇAO ALEATÓRIA PARA TESTES"));
    }

    @Test
    void deveValidarRoleERetornarRecursoNaoEncontrado2() throws Exception {
        this.mockMvc.perform(get("/api/v1/roles/role/PROFESSORRR")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Role não encontrada"));
    }

    @Test
    void deveBuscarTodasRolesERetornar200() throws Exception {
        this.mockMvc.perform(get("/api/v1/roles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isNotEmpty())
                .andExpect(jsonPath("$[0].id").value("aa55aa55aa55aa55aa55aa55aa55aa55"))
                .andExpect(jsonPath("$[0].role").value("ADMINISTRADOR"))
                .andExpect(jsonPath("$[0].descricao").value("DESCRIÇAO ALEATÓRIA PARA TESTES"));
    }

    @Test
    void deveVincularAcessoComSucessoERetornar204() throws Exception {
        this.mockMvc.perform(patch("/api/v1/roles/TESTE2/acessos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(buildVincularAcessosRequest("SCOPE_TEST:TEST2"))))
                .andDo(print())
                .andExpect(status().isNoContent());
    }

    @Test
    void vincularAcessoValidarRoleERetornarRecursoNaoEncontrado() throws Exception {
        this.mockMvc.perform(patch("/api/v1/roles/TESTE10/acessos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(buildVincularAcessosRequest("SCOPE_TEST:TEST2"))))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Role não encontrada"));
    }

    @Test
    void vincularAcessoValidarAcessoERetornarRecursoNaoEncontrado() throws Exception {
        this.mockMvc.perform(patch("/api/v1/roles/TESTE2/acessos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(buildVincularAcessosRequest("SCOPE_TEST:TEST10"))))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Acesso não encontrado:SCOPE_TEST:TEST10"));
    }
}
