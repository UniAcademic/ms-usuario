package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.controller.dto.PageResponse;
import br.com.uniacademic.msusuario.controller.dto.usuario.AtualizarUsuarioRequest;
import br.com.uniacademic.msusuario.exception.BadRequestException;
import br.com.uniacademic.msusuario.exception.NegocioException;
import br.com.uniacademic.msusuario.exception.RecursoNaoEncontradoException;
import br.com.uniacademic.msusuario.controller.dto.role.RoleRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.CreateUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioResponse;
import br.com.uniacademic.msusuario.model.Role;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import br.com.uniacademic.msusuario.queue.publisher.EventPublisher;
import br.com.uniacademic.msusuario.repository.RoleRepository;
import br.com.uniacademic.msusuario.repository.UsuarioRepository;
import br.com.uniacademic.msusuario.service.impl.UsuarioServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private EventPublisher eventPublisher;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    @Test
    void deveCriarUmUsuario() {
        Long numeroMatricula = 1L;

        when(usuarioRepository.gerarProximaMatricula())
                .thenReturn(numeroMatricula);

        when(passwordEncoder.encode("123"))
                .thenReturn("senha-criptografada");

        Role role = new Role("1", "ADMIN", "Administrador");

        when(roleRepository.findByRole("ADMIN"))
                .thenReturn(Optional.of(role));

        RoleRequest roleRequest = new RoleRequest("admin");

        CreateUsuarioRequest dto =
                new CreateUsuarioRequest(
                        "123",
                        "teste@email.com",
                        "889999999",
                        "João",
                        TipoUsuario.ALUNO,
                        Set.of(roleRequest)
                );

      UsuarioResponse response = usuarioService.criar(dto);
        assertNotNull(response);
        assertEquals("00000001", response.matricula());

        verify(usuarioRepository).gerarProximaMatricula();
        verify(roleRepository).findByRole("ADMIN");
        verify(passwordEncoder).encode("123");
        verify(usuarioRepository).save(any(Usuario.class));
    }

    @Test
    void criarUmUsuarioRetornaNegocioException() {
        when(usuarioRepository.existsByEmail(anyString()))
                .thenReturn(true);

        RoleRequest roleRequest = new RoleRequest("aluno");

        CreateUsuarioRequest dto =
                new CreateUsuarioRequest(
                        "123",
                        "teste@email.com",
                        "889999999",
                        "João",
                        TipoUsuario.ALUNO,
                        Set.of(roleRequest)
                );

        assertThatThrownBy(() -> usuarioService.criar(dto))
                .isInstanceOf(NegocioException.class)
                .hasMessage("Email já cadastrado");

        verify(usuarioRepository, never()).gerarProximaMatricula();
        verify(roleRepository, never()).findByRole(anyString());
        verify(passwordEncoder, never()).encode("anyString()");
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void criarUmUsuarioBadRequestException() {
        Long numeroMatricula = 1L;
        when(usuarioRepository.gerarProximaMatricula())
                .thenReturn(numeroMatricula);
        when(roleRepository.findByRole("ADMIN"))
                .thenReturn(Optional.empty());

        RoleRequest roleRequest = new RoleRequest("admin");

        CreateUsuarioRequest dto =
                new CreateUsuarioRequest(
                        "123",
                        "teste@email.com",
                        "889999999",
                        "João",
                        TipoUsuario.ALUNO,
                        Set.of(roleRequest)
                );

        assertThatThrownBy(() -> usuarioService.criar(dto))
                .isInstanceOf(BadRequestException.class)
                .hasMessage("role não encontrada: admin");

        verify(usuarioRepository).gerarProximaMatricula();
        verify(roleRepository).findByRole("ADMIN");
        verify(passwordEncoder, never()).encode(anyString());
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    void deveRetornarUmUsuarioPelaMatricular(){

        String Matricula = "1123";

        Usuario usuario = new Usuario();
        usuario.setMatricula(Matricula);
        when(usuarioRepository.findByMatricula(Matricula))
                .thenReturn(Optional.of(usuario));

        UsuarioResponse response = usuarioService.buscarPorMatricula(Matricula);

        assertNotNull(response);
        assertEquals(Matricula, response.matricula());

        verify(usuarioRepository).findByMatricula(Matricula);

    }

    @Test
    void buscarUmUsuarioPorMatriculaRecursoNaoEncontradoException(){
        when(usuarioRepository.findByMatricula(anyString()))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> usuarioService.buscarPorMatricula("00000000"))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("Usuário não encontrado");

        verify(usuarioRepository).findByMatricula(anyString());
    }

    @Test
    void deveRetornarUmUsuario(){
        String id = "1";

        Usuario usuario = new Usuario();
        usuario.setId(id);
        when(usuarioRepository.findById(id))
                .thenReturn(Optional.of(usuario));

        UsuarioResponse response = usuarioService.buscarPorId(id);

        assertNotNull(response);
        assertEquals(id, response.id());

        verify(usuarioRepository).findById(id);
    }

    @Test
    void buscarUmUsuarioPorIdRecursoNaoEncontradoException(){
        when(usuarioRepository.findById(anyString()))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> usuarioService.buscarPorId("1"))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("Usuário não encontrado");

        verify(usuarioRepository).findById(anyString());
    }

    @Test
    void deveRetornarListaDeUsuarios() {
        Usuario usuario = new Usuario();
        usuario.setId("1");

        Pageable pageable = PageRequest.of(0, 10, Sort.by("matricula").ascending());
        Page<Usuario> pageUsuarios = new PageImpl<>(List.of(usuario), pageable, 1);

        when(usuarioRepository.findAll(pageable))
                .thenReturn(pageUsuarios);

        Page<UsuarioResponse> page =
                usuarioService.buscarTodos(pageable);
        PageResponse<UsuarioResponse> pageResponse = PageResponse.of(page);

        assertNotNull(pageResponse);
        assertEquals(1, pageResponse.content().size());
        assertEquals(0, pageResponse.pageNumber());
        assertEquals(10, pageResponse.pageSize());
        assertEquals(1, pageResponse.totalElements());
        assertEquals(1, pageResponse.totalPages());

        verify(usuarioRepository).findAll(any(Pageable.class));
    }

    @Test
    void deveAtualizarUsuarioComSucesso() {

        String id = "1";

        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setEmail("antigo@email.com");
        usuario.setNome("Nome Antigo");
        usuario.setCelular("111111");

        AtualizarUsuarioRequest request =
                new AtualizarUsuarioRequest(
                        "novo@email.com",
                        "999999",
                        "Novo Nome"
                );

        when(usuarioRepository.findById(id))
                .thenReturn(Optional.of(usuario));

        when(usuarioRepository.save(any(Usuario.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        UsuarioResponse response =
                usuarioService.atualizarUsuario(id, request);

        verify(usuarioRepository).findById(id);
        verify(usuarioRepository).save(any(Usuario.class));

        assertNotNull(response);
        assertEquals("novo@email.com", response.email());
        assertEquals("999999", response.celular());
        assertEquals("Novo Nome", response.nome());
    }

    @Test
    void atualizarUsuarioNegocioException() {
        String id = "1";

        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setEmail("antigo@email.com");
        usuario.setNome("Nome Antigo");
        usuario.setCelular("111111");

        AtualizarUsuarioRequest request =
                new AtualizarUsuarioRequest(
                        "novo@email.com",
                        "999999",
                        "Novo Nome"
                );

        when(usuarioRepository.findById(id))
                .thenReturn(Optional.of(usuario));
        when(usuarioRepository.existsByEmail(request.email()))
                .thenReturn(true);

        assertThatThrownBy(() -> usuarioService.atualizarUsuario(id, request))
                .isInstanceOf(NegocioException.class)
                .hasMessage("Email já cadastrado");

        verify(usuarioRepository, times(1)).findById(id);
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void deveLancarExcecaoAoAtualizarUsuarioQuandoNaoEncontrado() {

        String id = "1";

        AtualizarUsuarioRequest request =
                new AtualizarUsuarioRequest(
                        "novo@email.com",
                        "999999",
                        "Novo Nome"
                );

        when(usuarioRepository.findById(id))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> usuarioService.atualizarUsuario(id, request))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("Usuário não encontrado");

        verify(usuarioRepository).findById(id);
        verify(usuarioRepository, never()).save(any());
    }
}