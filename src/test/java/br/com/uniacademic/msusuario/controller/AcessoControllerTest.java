package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.config.UnitTestsConfiguration;
import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoAtualizRequest;
import br.com.uniacademic.msusuario.controller.dto.acesso.CreateAcessoRequest;
import br.com.uniacademic.msusuario.exception.RecursoNaoEncontradoException;
import br.com.uniacademic.msusuario.service.impl.AcessoServiceImpl;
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
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        controllers = AcessoController.class
        //excludeAutoConfiguration = { SecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class }
)
@Import(UnitTestsConfiguration.class)
class AcessoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private AcessoServiceImpl acessoService;

    @Test
    void deveCriarAcesso() throws Exception{
        String id = ACESSO_RESPONSE_MOCK.id();
        when(this.acessoService.criar(CREATE_ACESSO_REQUEST_MOCK))
                .thenReturn(ACESSO_RESPONSE_MOCK);

        this.mockMvc.perform(post("/api/v1/acessos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(CREATE_ACESSO_REQUEST_MOCK)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/v1/acessos/" + id))
                .andExpect(jsonPath("$.id").value(ACESSO_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.acesso").value(ACESSO_RESPONSE_MOCK.acesso()))
                .andExpect(jsonPath("$.descricao").value(ACESSO_RESPONSE_MOCK.descricao()));

        verify(this.acessoService).criar(any(CreateAcessoRequest.class));
    }

    @Test
    void deveBuscarTodos() throws Exception{
        when(this.acessoService.buscarTodos(PAGEABLE_MOCK2))
                .thenReturn(PAGE_ACESSO_MOCK);

        this.mockMvc.perform(get("/api/v1/acessos")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(2)))
                .andExpect(jsonPath("$.content[0].id").value(ACESSO_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.content[0].acesso").value(ACESSO_RESPONSE_MOCK.acesso()))
                .andExpect(jsonPath("$.content[0].descricao").value(ACESSO_RESPONSE_MOCK.descricao()));

        verify(this.acessoService, times(1)).buscarTodos(any(Pageable.class));
    }

    @Test
    void deveBuscarPorId() throws Exception{
        when(this.acessoService.buscarPorId(anyString()))
                .thenReturn(ACESSO_RESPONSE_MOCK);

        this.mockMvc.perform(get("/api/v1/acessos/542b35e4d62c405783e8330a76c838e9")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(ACESSO_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.acesso").value(ACESSO_RESPONSE_MOCK.acesso()))
                .andExpect(jsonPath("$.descricao").value(ACESSO_RESPONSE_MOCK.descricao()));

        verify(this.acessoService).buscarPorId(anyString());
    }

    @Test
    void buscarPorIdRecursoNaoEncontradoException() throws Exception{
        when(this.acessoService.buscarPorId(anyString()))
                .thenThrow(new RecursoNaoEncontradoException("Acesso não encontrado"));

        this.mockMvc.perform(get("/api/v1/acessos/542b35e4d62c405783e8330a76c8")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Acesso não encontrado"));

        verify(this.acessoService).buscarPorId(anyString());
    }

    @Test
    void deveBuscarPorAcesso() throws Exception{
        when(this.acessoService.buscarPorAcesso(anyString()))
                .thenReturn(ACESSO_RESPONSE_MOCK);

        this.mockMvc.perform(get("/api/v1/acessos/acesso/READ")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(ACESSO_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.acesso").value(ACESSO_RESPONSE_MOCK.acesso()))
                .andExpect(jsonPath("$.descricao").value(ACESSO_RESPONSE_MOCK.descricao()));

        verify(this.acessoService).buscarPorAcesso(anyString());
    }

    @Test
    void buscarPorAcessoRecursoNaoEncontradoException() throws Exception{
        when(this.acessoService.buscarPorAcesso(anyString()))
                .thenThrow(new RecursoNaoEncontradoException("Acesso não encontrado"));

        this.mockMvc.perform(get("/api/v1/acessos/acesso/RE")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Acesso não encontrado"));

        verify(this.acessoService).buscarPorAcesso(anyString());
    }

    @Test
    void atualizarAcessorDeveAtualizarONomeDoAcesso() throws Exception {
        String id = ACESSO_RESPONSE_MOCK.id();
        AcessoAtualizRequest request = new AcessoAtualizRequest(
                "ALUNO",
                "Descricao do aluno aqui"
        );
        when(this.acessoService.atualizarAccesso(anyString(), any()))
                .thenReturn(ACESSO_RESPONSE_MOCK);

        this.mockMvc.perform(patch("/api/v1/acessos/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(ACESSO_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.acesso").value(ACESSO_RESPONSE_MOCK.acesso()))
                .andExpect(jsonPath("$.descricao").value(ACESSO_RESPONSE_MOCK.descricao()));

        verify(this.acessoService)
                .atualizarAccesso(anyString(), any());
    }

}