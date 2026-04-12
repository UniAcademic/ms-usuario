package br.com.uniacademic.msusuario.security;

import br.com.uniacademic.msusuario.model.Acesso;
import br.com.uniacademic.msusuario.model.Role;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class JwtUtilsTest {

    private JwtUtils jwtUtils;
    private CustomAuthentication authentication;

    private static final String SECRET_MOCK = "dGVzdGVzZWNyZXRrZXlmb3J1bml0dGVzdHNsb25nZW5vdWdoZm9yaG1hY3NoYTUxMg==";
    private static final Long EXPIRATION_TIME_MOCK = 3600000L;

    @BeforeEach
    void setUp() {
        this.jwtUtils = new JwtUtils();
        ReflectionTestUtils.setField(jwtUtils, "jwtSecret", SECRET_MOCK);
        ReflectionTestUtils.setField(jwtUtils, "jwtExpirationTime", EXPIRATION_TIME_MOCK);
        this.jwtUtils.init();

        Acesso acesso = Acesso.with("1", "CRIAR_USUARIO", "Criar usuario");
        Role role = Role.with("1", "ADMIN", "Administrador");
        role.adicionarAcessos(List.of(acesso));

        Usuario usuario = Usuario.novo("12345", "senha123", "email@test.com", "81999999999", "João", TipoUsuario.ADMINISTRADOR, Set.of(role));
        this.authentication = new CustomAuthentication(usuario);
    }

    @Test
    void deveGerarTokenComSucesso() {
        String token = this.jwtUtils.generateTokenForUser(this.authentication);

        assertThat(token).isNotNull();
        assertThat(token.split("\\.")).hasSize(3);
    }

    @Test
    void deveExtrairUsernameDoToken() {
        String token = this.jwtUtils.generateTokenForUser(authentication);

        String username = this.jwtUtils.getUsernameFromToken(token);

        assertThat(username).isEqualTo("12345");
    }

    @Test
    void deveValidarTokenValido() {
        String token = this.jwtUtils.generateTokenForUser(authentication);

        boolean isValid = this.jwtUtils.validateToken(token);

        assertThat(isValid).isTrue();
    }

    @Test
    void deveRetornarFalse_quandoTokenInvalido() {
        boolean isValid = this.jwtUtils.validateToken("token.invalido.qualquer");

        assertThat(isValid).isFalse();
    }

    @Test
    void deveRetornarFalse_quandoTokenVazio() {
        boolean isValid = this.jwtUtils.validateToken("");

        assertThat(isValid).isFalse();
    }

    @Test
    void deveRetornarFalse_quandoTokenExpirado() {
        ReflectionTestUtils.setField(this.jwtUtils, "jwtExpirationTime", -3600000L); // expirado 1h atrás

        String tokenExpirado = this.jwtUtils.generateTokenForUser(this.authentication);
        boolean isValid = this.jwtUtils.validateToken(tokenExpirado);

        assertThat(isValid).isFalse();
    }
}