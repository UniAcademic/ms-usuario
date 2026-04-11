package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.Exception.RecursoNaoEncontradoException;
import br.com.uniacademic.msusuario.controller.dto.role.RoleRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.CreateUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioResponse;
import br.com.uniacademic.msusuario.model.Role;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import br.com.uniacademic.msusuario.repository.RoleRepository;
import br.com.uniacademic.msusuario.repository.UsuarioRepository;
import br.com.uniacademic.msusuario.service.impl.UsuarioServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;
import java.util.Set;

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
    void deveRetornarListaDeUsuarios() {
        Usuario usuario = new Usuario();
        usuario.setId("1");

        when(usuarioRepository.findAll())
                .thenReturn(List.of(usuario));

        List<UsuarioResponse> response =
                usuarioService.buscarTodos();

        assertNotNull(response);
        assertEquals(1, response.size());

        verify(usuarioRepository).findAll();
    }

    @Test
    void deveLancarExcecaoQuandoNaoExistirUsuarios() {

        when(usuarioRepository.findAll())
                .thenReturn(List.of());

        assertThrows(
                RecursoNaoEncontradoException.class,
                () -> usuarioService.buscarTodos()
        );

        verify(usuarioRepository).findAll();
    }
}