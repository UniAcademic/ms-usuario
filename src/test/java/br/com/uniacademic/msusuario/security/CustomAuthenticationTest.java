package br.com.uniacademic.msusuario.security;

import br.com.uniacademic.msusuario.model.Acesso;
import br.com.uniacademic.msusuario.model.Role;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class CustomAuthenticationTest {

    private Usuario usuario;
    private CustomAuthentication customAuthentication;

    @BeforeEach
    void setUp() {
        Acesso acesso1 = Acesso.with("1", "CRIAR_USUARIO", "Criar usuario");
        Acesso acesso2 = Acesso.with("2", "DELETAR_USUARIO", "Deletar usuario");

        Role role = Role.with("1", "ADMIN", "Administrador");
        role.adicionarAcessos(List.of(acesso1, acesso2));

        usuario = Usuario.novo("12345", "senha123", "email@test.com", "81999999999", "João", TipoUsuario.ADMINISTRADOR, Set.of(role));

        customAuthentication = new CustomAuthentication(usuario);
    }

    @Test
    void deveInicializarComoAutenticado() {
        assertThat(customAuthentication.isAuthenticated()).isTrue();
    }

    @Test
    void deveRetornarAuthoritiesMapeadas() {
        Collection<? extends GrantedAuthority> authorities = customAuthentication.getAuthorities();

        assertThat(authorities).hasSize(2);
        assertThat(authorities)
                .extracting(GrantedAuthority::getAuthority)
                .containsExactlyInAnyOrder("CRIAR_USUARIO", "DELETAR_USUARIO");
    }

    @Test
    void deveRetornarNullEmGetCredentials() {
        assertThat(customAuthentication.getCredentials()).isNull();
    }

    @Test
    void deveRetornarUsuarioEmGetDetails() {
        assertThat(customAuthentication.getDetails()).isEqualTo(usuario);
    }

    @Test
    void deveRetornarUsuarioEmGetPrincipal() {
        assertThat(customAuthentication.getPrincipal()).isEqualTo(usuario);
    }

    @Test
    void deveAlterarEstadoDeAutenticacao() {
        customAuthentication.setAuthenticated(false);

        assertThat(customAuthentication.isAuthenticated()).isFalse();
    }

    @Test
    void deveRetornarListaVaziaQuandoUsuarioSemRoles() {
        Usuario usuarioSemRoles = Usuario.novo("99999", "senha123", "email@test.com", "81999999999", "Maria", TipoUsuario.ADMINISTRADOR, Set.of());
        CustomAuthentication auth = new CustomAuthentication(usuarioSemRoles);

        assertThat(auth.getAuthorities()).isEmpty();
    }
}