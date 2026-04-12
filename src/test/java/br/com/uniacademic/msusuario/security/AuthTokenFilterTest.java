package br.com.uniacademic.msusuario.security;

import br.com.uniacademic.msusuario.model.Acesso;
import br.com.uniacademic.msusuario.model.Role;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import br.com.uniacademic.msusuario.repository.UsuarioRepository;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.context.SecurityContextHolder;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthTokenFilterTest {

    @Mock
    private JwtUtils jwtUtils;

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private FilterChain filterChain;

    @InjectMocks
    private AuthTokenFilter authTokenFilter;

    private Usuario usuario;
    private static final String TOKEN = "token.valido.qualquer";
    private static final String BEARER_TOKEN = "Bearer " + TOKEN;

    @BeforeEach
    void setUp() {
        Acesso acesso = Acesso.with("1", "CRIAR_USUARIO", "Criar usuario");
        Role role = Role.with("1", "ADMIN", "Administrador");
        role.adicionarAcessos(List.of(acesso));

        usuario = Usuario.novo("12345", "senha123", "email@test.com", "81999999999", "João", TipoUsuario.ADMINISTRADOR, Set.of(role));
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext(); // limpa o contexto após cada teste
    }

    @Test
    void deveAutenticarQuandoTokenValido() throws Exception {
        when(this.request.getHeader("Authorization")).thenReturn(BEARER_TOKEN);
        when(this.jwtUtils.validateToken(TOKEN)).thenReturn(true);
        when(this.jwtUtils.getUsernameFromToken(TOKEN)).thenReturn("12345");
        when(this.usuarioRepository.findByMatriculaComAcessos("12345")).thenReturn(Optional.of(this.usuario));

        this.authTokenFilter.doFilterInternal(this.request, this.response, this.filterChain);

        assertThat(SecurityContextHolder.getContext().getAuthentication()).isNotNull();
        assertThat(SecurityContextHolder.getContext().getAuthentication().getPrincipal()).isEqualTo(this.usuario);
        verify(this.filterChain, times(1)).doFilter(this.request, this.response);
    }

    @Test
    void deveContinuarFiltroQuandoHeaderAusente() throws Exception {
        when(this.request.getHeader("Authorization")).thenReturn(null);

        this.authTokenFilter.doFilterInternal(this.request, this.response, this.filterChain);

        assertThat(SecurityContextHolder.getContext().getAuthentication()).isNull();
        verify(filterChain, times(1)).doFilter(this.request, this.response);
        verifyNoInteractions(this.jwtUtils);
    }

    @Test
    void deveContinuarFiltroQuandoTokenInvalido() throws Exception {
        when(this.request.getHeader("Authorization")).thenReturn(BEARER_TOKEN);
        when(this.jwtUtils.validateToken(TOKEN)).thenReturn(false);

        this.authTokenFilter.doFilterInternal(this.request, this.response, this.filterChain);

        assertThat(SecurityContextHolder.getContext().getAuthentication()).isNull();
        verify(this.filterChain, times(1)).doFilter(this.request, this.response);
        verifyNoInteractions(this.usuarioRepository);
    }

    @Test
    void deveRetornar500QuandoUsuarioNaoEncontrado() throws Exception {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);

        when(this.request.getHeader("Authorization")).thenReturn(BEARER_TOKEN);
        when(this.jwtUtils.validateToken(TOKEN)).thenReturn(true);
        when(this.jwtUtils.getUsernameFromToken(TOKEN)).thenReturn("12345");
        when(this.usuarioRepository.findByMatriculaComAcessos("12345")).thenReturn(Optional.empty());
        when(this.response.getWriter()).thenReturn(printWriter);

        this. authTokenFilter.doFilterInternal(this.request, this.response, this.filterChain);

        verify(this.response).setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        verify(this.filterChain, never()).doFilter(this.request, this.response);
    }

    @Test
    void deveRetornar401_quandoJwtException() throws Exception {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);

        when(this.request.getHeader("Authorization")).thenReturn(BEARER_TOKEN);
        when(this.jwtUtils.validateToken(TOKEN)).thenThrow(new JwtException("Token expirado"));
        when(this.response.getWriter()).thenReturn(printWriter);

        this.authTokenFilter.doFilterInternal(this.request, this.response, this.filterChain);

        verify(this.response).setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        assertThat(stringWriter.toString()).contains("Token expirado");
        assertThat(stringWriter.toString()).contains("Token inválido ou expirado, faça login e tente novamente!");
        verify(this.filterChain, never()).doFilter(this.request, this.response);
    }

    @Test
    void deveIgnorarQuandoHeaderSemPrefixoBearer() throws Exception {
        when(this.request.getHeader("Authorization")).thenReturn("Basic dXNlcjpwYXNz");

        this.authTokenFilter.doFilterInternal(this.request, this.response, this.filterChain);

        assertThat(SecurityContextHolder.getContext().getAuthentication()).isNull();
        verify(this.filterChain, times(1)).doFilter(this.request, this.response);
        verifyNoInteractions(this.jwtUtils);
    }
}