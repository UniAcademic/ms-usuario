package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.controller.dto.role.AtualizarRoleRequest;
import br.com.uniacademic.msusuario.exception.RecursoNaoEncontradoException;
import br.com.uniacademic.msusuario.config.UnitTestsConfiguration;
import br.com.uniacademic.msusuario.controller.dto.role.CreateRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.VincularDesvincularAcessosRequest;
import br.com.uniacademic.msusuario.service.impl.RoleServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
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

@WebMvcTest(
        controllers = RoleController.class
        //excludeAutoConfiguration = { SecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class }
)
@Import(UnitTestsConfiguration.class)
public class RoleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private RoleServiceImpl roleService;

    @Test
    void deveCriarRoleComSucesso() throws Exception {
        String id = ROLE_RESPONSE_MOCK.id();
        when(this.roleService.criar(any(CreateRoleRequest.class))).thenReturn(ROLE_RESPONSE_MOCK);

        this.mockMvc.perform(post("/api/v1/roles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(CREATE_ROLE_REQUEST_MOCK)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/v1/roles/" + id))
                .andExpect(jsonPath("$.id").value(ROLE_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.role").value(ROLE_RESPONSE_MOCK.role()))
                .andExpect(jsonPath("$.descricao").value(ROLE_RESPONSE_MOCK.descricao()));

        verify(this.roleService, times(1)).criar(any(CreateRoleRequest.class));
    }

    @Test
    void deveBuscarRolePorRoleComSucesso() throws Exception{
        when(this.roleService.buscarPorRole(anyString()))
                .thenReturn(ROLE_RESPONSE_MOCK);

        this.mockMvc.perform(get("/api/v1/roles/role/ADMIN")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(ROLE_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.role").value(ROLE_RESPONSE_MOCK.role()))
                .andExpect(jsonPath("$.descricao").value(ROLE_RESPONSE_MOCK.descricao()));

        verify(this.roleService, times(1)).buscarPorRole(anyString());
    }

    @Test
    void buscarRolePorRoleComErroRoleNaoEncontrada() throws Exception{
        when(this.roleService.buscarPorRole(anyString()))
                .thenThrow(new RecursoNaoEncontradoException("Role não encontrada"));

        this.mockMvc.perform(get("/api/v1/roles/role/ADM")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Role não encontrada"));

        verify(this.roleService, times(1)).buscarPorRole(anyString());
    }

    @Test
    void deveBuscarRolePorIdComSucesso() throws Exception{
        when(this.roleService.buscarPorId(anyString()))
                .thenReturn(ROLE_RESPONSE_MOCK);

        this.mockMvc.perform(get("/api/v1/roles/90ba1407dfc3409887dfca863dd73c00")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(ROLE_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.role").value(ROLE_RESPONSE_MOCK.role()))
                .andExpect(jsonPath("$.descricao").value(ROLE_RESPONSE_MOCK.descricao()));

        verify(this.roleService, times(1)).buscarPorId(anyString());
    }

    @Test
    void buscarRolePorIdComErroRoleNaoEncontrada() throws Exception{
        when(this.roleService.buscarPorId(anyString()))
                .thenThrow(new RecursoNaoEncontradoException("Role não encontrada"));

        this.mockMvc.perform(get("/api/v1/roles/90ba1407dfc3409887dfca863dd73c")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Role não encontrada"));

        verify(this.roleService, times(1)).buscarPorId(anyString());
    }

    @Test
    void deveBuscarTodasRolesComSucesso() throws Exception {
        when(this.roleService.buscarRolesAcessos()).thenReturn(ROLE_RESPONSE_LIST_MOCK);

        this.mockMvc.perform(get("/api/v1/roles")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$.[0].id").value(ROLE_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.[0].role").value(ROLE_RESPONSE_MOCK.role()))
                .andExpect(jsonPath("$.[0].descricao").value(ROLE_RESPONSE_MOCK.descricao()));

        verify(this.roleService, times(1)).buscarRolesAcessos();
    }

    @Test
    void deveVincularAcessosComSucesso() throws Exception {
        doNothing().when(this.roleService).vincularAcessos(anyString(), any(VincularDesvincularAcessosRequest.class));

        this.mockMvc.perform(patch("/api/v1/roles/ADMIN/acessos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(VINCULAR_ACESSOS_REQUEST_MOCK)))
                .andDo(print())
                .andExpect(status().isNoContent());

        verify(this.roleService, times(1)).vincularAcessos(anyString() ,any(VincularDesvincularAcessosRequest.class));
    }

    @Test
    void vincularAcessosRecursoNaoEncontradoException() throws Exception {
        doThrow(new RecursoNaoEncontradoException("Role não encontrada"))
                .when(this.roleService).vincularAcessos(anyString(), any(VincularDesvincularAcessosRequest.class));

        this.mockMvc.perform(patch("/api/v1/roles/ADMIN/acessos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(VINCULAR_ACESSOS_REQUEST_MOCK)))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Role não encontrada"));

        verify(this.roleService, times(1)).vincularAcessos(anyString() ,any(VincularDesvincularAcessosRequest.class));
    }

    @Test
    void deveDesvincularAcessosComSucesso() throws Exception {
        doNothing().when(this.roleService).desvincularAcessos(anyString(), any(VincularDesvincularAcessosRequest.class));

        this.mockMvc.perform(delete("/api/v1/roles/ADMIN/acessos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(VINCULAR_ACESSOS_REQUEST_MOCK)))
                .andDo(print())
                .andExpect(status().isNoContent());

        verify(this.roleService, times(1)).desvincularAcessos(anyString() ,any(VincularDesvincularAcessosRequest.class));
    }

    @Test
    void desvincularAcessosRecursoNaoEncontradoException() throws Exception {
        doThrow(new RecursoNaoEncontradoException("Role não encontrada"))
                .when(this.roleService).desvincularAcessos(anyString(), any(VincularDesvincularAcessosRequest.class));

        this.mockMvc.perform(delete("/api/v1/roles/ADMIN/acessos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(VINCULAR_ACESSOS_REQUEST_MOCK)))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensagem").value("Role não encontrada"));

        verify(this.roleService, times(1)).desvincularAcessos(anyString() ,any(VincularDesvincularAcessosRequest.class));
    }

    @Test
    void atualizarRoleDeveAtualizarONomeDoRole() throws Exception {

        String id = ROLE_RESPONSE_MOCK.id();

        AtualizarRoleRequest request =
                new AtualizarRoleRequest(
                        "ALUNO",
                        "Descricao do aluno aqui"
                );

        when(this.roleService.atualizarRole(anyString(), any()))
                .thenReturn(ROLE_RESPONSE_MOCK);

        this.mockMvc.perform(patch("/api/v1/roles/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(ROLE_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$.role").value(ROLE_RESPONSE_MOCK.role()))
                .andExpect(jsonPath("$.descricao").value(ROLE_RESPONSE_MOCK.descricao()));

        verify(this.roleService)
                .atualizarRole(anyString(), any());
    }

    @Test
    void deveBuscarRolesAcessosComSucesso() throws Exception {
        when(this.roleService.buscarRolesAcessos())
                .thenReturn(ROLE_RESPONSE_LIST_MOCK);

        this.mockMvc.perform(get("/api/v1/roles")
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].id").value(ROLE_RESPONSE_MOCK.id()))
                .andExpect(jsonPath("$[0].role").value(ROLE_RESPONSE_MOCK.role()))
                .andExpect(jsonPath("$[0].descricao").value(ROLE_RESPONSE_MOCK.descricao()));

        verify(this.roleService, times(1))
                .buscarRolesAcessos();
    }

}
