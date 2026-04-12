package br.com.uniacademic.msusuario.security;

import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import br.com.uniacademic.msusuario.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomAuthenticationProviderTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private CustomAuthenticationProvider customAuthenticationProvider;

    private Usuario usuario;
    private Authentication authentication;

    @BeforeEach
    void setUp() {
        usuario = Usuario.novo("12345", "senhaCriptografada", "email@test.com", "81999999999", "João", TipoUsuario.ADMINISTRADOR, Set.of());
        authentication = new UsernamePasswordAuthenticationToken("12345", "senha123");
    }

    @Test
    void deveAutenticarComSucesso() {
        when(this.usuarioRepository.findByMatriculaComAcessos("12345")).thenReturn(Optional.of(usuario));
        when(this.passwordEncoder.matches("senha123", usuario.getSenha())).thenReturn(true);

        Authentication result = this.customAuthenticationProvider.authenticate(authentication);

        assertThat(result).isNotNull();
        assertThat(result).isInstanceOf(CustomAuthentication.class);
        assertThat(result.isAuthenticated()).isTrue();
        assertThat(result.getPrincipal()).isEqualTo(usuario);

        verify(this.usuarioRepository, times(1)).findByMatriculaComAcessos("12345");
        verify(this.passwordEncoder, times(1)).matches("senha123", usuario.getSenha());
    }

    @Test
    void deveLancarExcecao_quandoMatriculaNaoEncontrada() {
        when(this.usuarioRepository.findByMatriculaComAcessos("12345")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> this.customAuthenticationProvider.authenticate(authentication))
                .isInstanceOf(UsernameNotFoundException.class)
                .hasMessage("Matricula ou senha incorretos.");

        verify(this.usuarioRepository, times(1)).findByMatriculaComAcessos("12345");
        verifyNoInteractions(passwordEncoder);
    }

    @Test
    void deveLancarExcecao_quandoSenhaIncorreta() {
        when(this.usuarioRepository.findByMatriculaComAcessos("12345")).thenReturn(Optional.of(usuario));
        when(this.passwordEncoder.matches("senha123", usuario.getSenha())).thenReturn(false);

        assertThatThrownBy(() -> this.customAuthenticationProvider.authenticate(authentication))
                .isInstanceOf(UsernameNotFoundException.class)
                .hasMessage("Matricula ou senha incorretos.");

        verify(this.usuarioRepository, times(1)).findByMatriculaComAcessos("12345");
        verify(this.passwordEncoder, times(1)).matches("senha123", usuario.getSenha());
    }

    @Test
    void deveSuportarUsernamePasswordAuthenticationToken() {
        boolean supports = this.customAuthenticationProvider.supports(UsernamePasswordAuthenticationToken.class);

        assertThat(supports).isTrue();
    }
}
