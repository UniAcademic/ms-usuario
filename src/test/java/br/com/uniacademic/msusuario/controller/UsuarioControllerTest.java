package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.controller.dto.usuario.AtualizarUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioFiltro;
import br.com.uniacademic.msusuario.exception.NegocioException;
import br.com.uniacademic.msusuario.exception.RecursoNaoEncontradoException;
import br.com.uniacademic.msusuario.config.UnitTestsConfiguration;
import br.com.uniacademic.msusuario.controller.dto.usuario.CreateUsuarioRequest;
import br.com.uniacademic.msusuario.service.impl.UsuarioServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static br.com.uniacademic.msusuario.mock.Mock.*;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(
        controllers = UsuarioController.class
        //excludeAutoConfiguration = { SecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class }
)
@Import(UnitTestsConfiguration.class)
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private UsuarioServiceImpl usuarioService;

    @Test
    void deveCriarUsuarioComSucesso() throws Exception {
        String id = USUARIO_RESPONSE_MOCK.id();
        when(this.usuarioService.criar(CREATE_USUARIO_REQUEST_MOCK)).thenReturn(USUARIO_RESPONSE_MOCK);

        this.mockMvc.perform(post("/api/v1/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(CREATE_USUARIO_REQUEST_MOCK)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/v1/usuarios/" + id))
                .andExpect(jsonPath("$.id").value(USUARIO_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.matricula").value(USUARIO_RESPONSE_MOCK.matricula()))
                .andExpect(jsonPath("$.email").value(USUARIO_RESPONSE_MOCK.email()))
                .andExpect(jsonPath("$.celular").value(USUARIO_RESPONSE_MOCK.celular()))
                .andExpect(jsonPath("$.nome").value(USUARIO_RESPONSE_MOCK.nome()));

        verify(this.usuarioService, times(1)).criar(any(CreateUsuarioRequest.class));
    }

    @Test
    void criarUsuarioRetornaNegocioException() throws Exception {
        when(this.usuarioService.criar(CREATE_USUARIO_REQUEST_MOCK)).
                thenThrow(new NegocioException("Email já cadastrado"));

        this.mockMvc.perform(post("/api/v1/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(CREATE_USUARIO_REQUEST_MOCK)))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem").value("Email já cadastrado"));

        verify(this.usuarioService, times(1)).criar(any(CreateUsuarioRequest.class));
    }

    @Test
    void deveBuscarUsuarioPorIdComSucesso() throws Exception{
        when(this.usuarioService.buscarPorId(anyString()))
                .thenReturn(USUARIO_RESPONSE_MOCK);

        this.mockMvc.perform(get("/api/v1/usuarios/8604c7ca8e424d3490bde52245e6f20b")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(USUARIO_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.matricula").value(USUARIO_RESPONSE_MOCK.matricula()))
                .andExpect(jsonPath("$.email").value(USUARIO_RESPONSE_MOCK.email()))
                .andExpect(jsonPath("$.celular").value(USUARIO_RESPONSE_MOCK.celular()))
                .andExpect(jsonPath("$.nome").value(USUARIO_RESPONSE_MOCK.nome()));

        verify(this.usuarioService, times(1)).buscarPorId(anyString());
    }

    @Test
    void buscarUsuarioPorIdRecursoNaoEncontradoException() throws Exception{
        when(this.usuarioService.buscarPorId(anyString()))
                .thenThrow(new RecursoNaoEncontradoException("Usuário não encontrada"));

        this.mockMvc.perform(get("/api/v1/usuarios/8604c7ca8e424d3490bde52245e6f20b")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Usuário não encontrada"));

        verify(this.usuarioService, times(1)).buscarPorId(anyString());
    }

    @Test
    void deveBuscarUsuarioPorMatriculaComSucesso() throws Exception{
        when(this.usuarioService.buscarPorMatricula(anyString()))
                .thenReturn(USUARIO_RESPONSE_MOCK);

        this.mockMvc.perform(get("/api/v1/usuarios/matricula/00000000")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(USUARIO_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.matricula").value(USUARIO_RESPONSE_MOCK.matricula()))
                .andExpect(jsonPath("$.email").value(USUARIO_RESPONSE_MOCK.email()))
                .andExpect(jsonPath("$.celular").value(USUARIO_RESPONSE_MOCK.celular()))
                .andExpect(jsonPath("$.nome").value(USUARIO_RESPONSE_MOCK.nome()));

        verify(this.usuarioService, times(1)).buscarPorMatricula(anyString());
    }

    @Test
    void buscarUsuarioPorMatriculaRecursoNaoEncontradoException() throws Exception{
        when(this.usuarioService.buscarPorMatricula(anyString()))
                .thenThrow(new RecursoNaoEncontradoException("Usuário não encontrada"));

        this.mockMvc.perform(get("/api/v1/usuarios/matricula/00000000")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Usuário não encontrada"));

        verify(this.usuarioService, times(1)).buscarPorMatricula(anyString());
    }

    @Test
    void deveBuscarTodosUsuariosComSucesso() throws Exception{
        when(this.usuarioService.buscarTodos(new UsuarioFiltro(null, null, null),PAGEABLE_MOCK))
                .thenReturn(PAGE_USUARIO_MOCK);

        this.mockMvc.perform(get("/api/v1/usuarios")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(1)))
                .andExpect(jsonPath("$.content[0].id").value(USUARIO_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.content[0].matricula").value(USUARIO_RESPONSE_MOCK.matricula()))
                .andExpect(jsonPath("$.content[0].email").value(USUARIO_RESPONSE_MOCK.email()))
                .andExpect(jsonPath("$.content[0].celular").value(USUARIO_RESPONSE_MOCK.celular()))
                .andExpect(jsonPath("$.content[0].nome").value(USUARIO_RESPONSE_MOCK.nome()));

        verify(this.usuarioService, times(1)).buscarTodos(any(UsuarioFiltro.class), any(Pageable.class));
    }

    @Test
    void atualizarUsuarioDeveAtualizarUsuarioComSucesso() throws Exception {

        String id = USUARIO_RESPONSE_MOCK.id();

        AtualizarUsuarioRequest request =
                new AtualizarUsuarioRequest(
                        "usuario@gmail.com",
                        "81999999999",
                        "Usuario Atualizado"
                );

        when(usuarioService.atualizarUsuario(anyString(), any()))
                .thenReturn(USUARIO_RESPONSE_MOCK);

        mockMvc.perform(patch("/api/v1/usuarios/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(USUARIO_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.email").value(USUARIO_RESPONSE_MOCK.email()))
                .andExpect(jsonPath("$.celular").value(USUARIO_RESPONSE_MOCK.celular()))
                .andExpect(jsonPath("$.nome").value(USUARIO_RESPONSE_MOCK.nome()));

        verify(usuarioService)
                .atualizarUsuario(anyString(), any());
    }

    @Test
    void atualizarUsuarioRetornaNegocioException() throws Exception {
        String id = USUARIO_RESPONSE_MOCK.id();

        AtualizarUsuarioRequest request =
                new AtualizarUsuarioRequest(
                        "usuario@gmail.com",
                        "81999999999",
                        "Usuario Atualizado"
                );

        when(this.usuarioService.atualizarUsuario(id, request)).
                thenThrow(new NegocioException("Email já cadastrado"));

        this.mockMvc.perform(patch("/api/v1/usuarios/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(request)))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem").value("Email já cadastrado"));

        verify(this.usuarioService, times(1)).atualizarUsuario(anyString(), any(AtualizarUsuarioRequest.class));
    }
}
