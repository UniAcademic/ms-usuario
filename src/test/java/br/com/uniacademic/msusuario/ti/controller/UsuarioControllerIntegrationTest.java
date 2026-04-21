package br.com.uniacademic.msusuario.ti.controller;

import br.com.uniacademic.msusuario.controller.dto.usuario.AtualizarUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.CreateUsuarioRequest;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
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
import org.testcontainers.containers.RabbitMQContainer;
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
public class UsuarioControllerIntegrationTest extends IntegrationTestBase {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:17")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @Container
    static RabbitMQContainer rabbitmq = new RabbitMQContainer("rabbitmq:3.12-management");

    @DynamicPropertySource
    static void properties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        registry.add("spring.rabbitmq.host", rabbitmq::getHost);
        registry.add("spring.rabbitmq.port", rabbitmq::getAmqpPort);
        registry.add("spring.rabbitmq.username", rabbitmq::getAdminUsername);
        registry.add("spring.rabbitmq.password", rabbitmq::getAdminPassword);
    }

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void deveCriarUsuarioComSucessoERetornar201() throws Exception {
        CreateUsuarioRequest createUsuarioRequest = buildCreateUsuarioRequest(
                "test@gmail.com", "11999999999", "Aluno Teste", TipoUsuario.ALUNO, "ALUNO"
        );

        this.mockMvc.perform(post("/api/v1/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(createUsuarioRequest)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", matchesPattern(".*/api/v1/usuarios/.*")))
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.nome").value("Aluno Teste"))
                .andExpect(jsonPath("$.email").value("test@gmail.com"))
                .andExpect(jsonPath("$.matricula").isNotEmpty())
                .andExpect(jsonPath("$.senha").doesNotExist());
    }

    @Test
    void deveValidarEmailEmCreateRequestERetornarNegocioException() throws Exception {
        CreateUsuarioRequest createUsuarioRequest = buildCreateUsuarioRequest(
                "joao@uniacademic.com", "11999999999", "Aluno Teste", TipoUsuario.ALUNO, "ALUNO"
        );

        this.mockMvc.perform(post("/api/v1/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(createUsuarioRequest)))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem").value("Email já cadastrado"));
    }

    @Test
    void deveValidarRoleIncorretaERetornarBadRequestException() throws Exception {
        CreateUsuarioRequest createUsuarioRequest = buildCreateUsuarioRequest(
                "test2@gmail.com", "11999999999", "Aluno Teste", TipoUsuario.ALUNO, "INVALID_ROLE"
        );

        this.mockMvc.perform(post("/api/v1/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(createUsuarioRequest)))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem").value("role não encontrada: INVALID_ROLE"));
    }

    @Test
    void deveValidarAutorizacaoERetornarForbbiden() throws Exception {
        CreateUsuarioRequest createUsuarioRequest = buildCreateUsuarioRequest(
                "test@gmail.com", "11999999999", "Aluno Teste", TipoUsuario.ALUNO, "ALUNO"
        );

        this.mockMvc.perform(post("/api/v1/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000002"))
                        .content(this.objectMapper.writeValueAsString(createUsuarioRequest)))
                .andDo(print())
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(403))
                .andExpect(jsonPath("$.mensagem").value("Acesso proibido"));
    }

    @Test
    void deveBuscarUsuarioPorIdERetornar200() throws Exception {
        this.mockMvc.perform(get("/api/v1/usuarios/ffeeddccbbaa99887766554433221100")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("ffeeddccbbaa99887766554433221100"))
                .andExpect(jsonPath("$.nome").value("João Silva"))
                .andExpect(jsonPath("$.email").value("joao@uniacademic.com"))
                .andExpect(jsonPath("$.matricula").value("00000002"))
                .andExpect(jsonPath("$.senha").doesNotExist());
    }

    @Test
    void deveBuscarUsuarioPorIdERetornarRecursoNaoEncontradoException() throws Exception {
        this.mockMvc.perform(get("/api/v1/usuarios/ffeeddccbbaa99887766554")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Usuário não encontrado"));
    }

    @Test
    void deveBuscarUsuarioPorMatriculaERetornar200() throws Exception {
        this.mockMvc.perform(get("/api/v1/usuarios/matricula/00000002")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("ffeeddccbbaa99887766554433221100"))
                .andExpect(jsonPath("$.nome").value("João Silva"))
                .andExpect(jsonPath("$.email").value("joao@uniacademic.com"))
                .andExpect(jsonPath("$.matricula").value("00000002"))
                .andExpect(jsonPath("$.senha").doesNotExist());
    }

    @Test
    void deveBuscarUsuarioPorMatriculaERetornarRecursoNaoEncontradoException() throws Exception {
        this.mockMvc.perform(get("/api/v1/usuarios/matricula/00000000")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Usuário não encontrado"));
    }

    @Test
    void deveBuscarTodosUsuarioERetornar200() throws Exception {
        this.mockMvc.perform(get("/api/v1/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001")))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isNotEmpty())
                .andExpect(jsonPath("$.content[1].nome").value("João Silva"))
                .andExpect(jsonPath("$.content[1].email").value("joao@uniacademic.com"))
                .andExpect(jsonPath("$.content[1].matricula").value("00000002"))
                .andExpect(jsonPath("$.content[1].senha").doesNotExist());
    }

    @Test
    void deveAtualizarUsuarioComSucessoERetornar200() throws Exception {
        AtualizarUsuarioRequest atualizarUsuarioRequest = buildAtualizarUsuarioRequest(
                "mariaAtualizacao@uniacademic.com", "1111111111", "Aluna Teste Atualizado"
        );

        this.mockMvc.perform(patch("/api/v1/usuarios/abcdef1234567890fedcba0987654321")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(atualizarUsuarioRequest)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.nome").value("Aluna Teste Atualizado"))
                .andExpect(jsonPath("$.email").value("mariaAtualizacao@uniacademic.com"))
                .andExpect(jsonPath("$.matricula").isNotEmpty())
                .andExpect(jsonPath("$.senha").doesNotExist());
    }

    @Test
    void deveAtualizarApenasUmAtributoDoUsuarioERetornar200() throws Exception {
        AtualizarUsuarioRequest atualizarUsuarioRequest = buildAtualizarUsuarioRequest(
                null, null, "Aluna Teste Atualizado"
        );

        this.mockMvc.perform(patch("/api/v1/usuarios/abcdef1234567890fedcba0987654321")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(atualizarUsuarioRequest)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.nome").value("Aluna Teste Atualizado"))
                .andExpect(jsonPath("$.email").value("maria@uniacademic.com"))
                .andExpect(jsonPath("$.celular").value("81999990003"))
                .andExpect(jsonPath("$.matricula").isNotEmpty())
                .andExpect(jsonPath("$.senha").doesNotExist());
    }

    @Test
    void deveValidarEmailEmAtualizarRequestERetornarNegocioException() throws Exception {
        AtualizarUsuarioRequest atualizarUsuarioRequest = buildAtualizarUsuarioRequest(
                "joao@uniacademic.com", "1111111111", "Aluna Teste Atualizado"
        );

        this.mockMvc.perform(patch("/api/v1/usuarios/abcdef1234567890fedcba0987654321")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + autenticar("00000001"))
                        .content(this.objectMapper.writeValueAsString(atualizarUsuarioRequest)))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.timesTamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem").value("Email já cadastrado"));
    }
}
