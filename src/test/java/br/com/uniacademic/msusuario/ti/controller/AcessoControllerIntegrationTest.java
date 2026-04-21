package br.com.uniacademic.msusuario.ti.controller;

import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoAtualizRequest;
import br.com.uniacademic.msusuario.controller.dto.acesso.CreateAcessoRequest;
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
public class AcessoControllerIntegrationTest extends IntegrationTestBase {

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
    void deveCriarAcessoComSucessoERetornar201() throws Exception {
        CreateAcessoRequest createAcessoRequest = buildCreateAcessoRequest(
                "SCOPE_TEST:TEST", "Acesso teste para integração"
        );

        this.mockMvc.perform(post("/api/v1/acessos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(createAcessoRequest)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", matchesPattern(".*/api/v1/acessos/.*")))
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.acesso").value("SCOPE_TEST:TEST"))
                .andExpect(jsonPath("$.descricao").value("Acesso teste para integração"));
    }

    @Test
    void deveValidarAutorizacaoERetornarForbbiden() throws Exception {
        CreateAcessoRequest createAcessoRequest = buildCreateAcessoRequest(
                "SCOPE_TEST:TEST", "Acesso teste para integração"
        );

        this.mockMvc.perform(post("/api/v1/acessos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000002"))
                        .content(this.objectMapper.writeValueAsString(createAcessoRequest)))
                .andDo(print())
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(403))
                .andExpect(jsonPath("$.mensagem").value("Acesso proibido"));
    }

    @Test
    void deveAtualizarAcessoComSucessoERetornar200() throws Exception {
        AcessoAtualizRequest acessoAtualizRequest = buildAcessoAtualizRequest(
                "SCOPE_TEST:TEST3", "Acesso teste3 para integração"
        );

        this.mockMvc.perform(patch("/api/v1/acessos/4d403029ba90497491f86b018142abb9")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(acessoAtualizRequest)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.acesso").value("SCOPE_TEST:TEST3"))
                .andExpect(jsonPath("$.descricao").value("Acesso teste3 para integração"));
    }

    @Test
    void atualizarAcessoValidarAcessoERetornarRecursoNaoEncontrado() throws Exception {
        AcessoAtualizRequest acessoAtualizRequest = buildAcessoAtualizRequest(
                "SCOPE_TEST:TEST3", "Acesso teste3 para integração"
        );

        this.mockMvc.perform(patch("/api/v1/acessos/4d403029ba")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(acessoAtualizRequest)))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("acesso não encontrado"));
    }

    @Test
    void deveAtualizarAcessoApenasUmAtributoERetornar200() throws Exception {
        AcessoAtualizRequest acessoAtualizRequest = buildAcessoAtualizRequest(
                null, "Acesso teste3 para integração"
        );

        this.mockMvc.perform(patch("/api/v1/acessos/4d403029ba90497491f86b018142abb9")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(acessoAtualizRequest)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.acesso").value("SCOPE_TEST:TEST2"))
                .andExpect(jsonPath("$.descricao").value("Acesso teste3 para integração"));
    }

    @Test
    void deveBuscarAcessoPorIdERetornar200() throws Exception {
        this.mockMvc.perform(get("/api/v1/acessos/ffeeddccbbaa00998877665544332211")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.acesso").value("SCOPE_STATUS:STATUS"))
                .andExpect(jsonPath("$.descricao").value("DESCRIÇAO ALEATÓRIA PARA TESTES"));
    }

    @Test
    void deveValidarAcessoERetornarRecursoNaoEncontrado() throws Exception {
        this.mockMvc.perform(get("/api/v1/acessos/ffeeddccbbaa009988")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Acesso não encontrado"));
    }

    @Test
    void deveBuscarAcessoPorAcessoERetornar200() throws Exception {
        this.mockMvc.perform(get("/api/v1/acessos/acesso/SCOPE_STATUS:STATUS")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.acesso").value("SCOPE_STATUS:STATUS"))
                .andExpect(jsonPath("$.descricao").value("DESCRIÇAO ALEATÓRIA PARA TESTES"));
    }

    @Test
    void deveValidarAcessoERetornarRecursoNaoEncontrado2() throws Exception {
        this.mockMvc.perform(get("/api/v1/acessos/acesso/SCOPE_STATUS:INVALIDO")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Acesso não encontrado"));
    }

    @Test
    void deveBuscarTodosAcessosERetornar200() throws Exception {
        this.mockMvc.perform(get("/api/v1/acessos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isNotEmpty())
                .andExpect(jsonPath("$.content[0].id").isNotEmpty())
                .andExpect(jsonPath("$.content[0].acesso").isNotEmpty())
                .andExpect(jsonPath("$.content[0].descricao").isNotEmpty());
    }
}
