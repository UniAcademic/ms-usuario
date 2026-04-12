package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginRequest;
import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginResponse;
import br.com.uniacademic.msusuario.controller.dto.auth.RefreshTokenRequest;
import br.com.uniacademic.msusuario.model.RefreshToken;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.security.CustomAuthentication;
import br.com.uniacademic.msusuario.security.JwtUtils;
import br.com.uniacademic.msusuario.service.impl.AuthLoginServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthLoginServiceImplTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtUtils jwtUtils;

    @Mock
    private RefreshTokenService refreshTokenService;

    @InjectMocks
    private AuthLoginServiceImpl authLoginService;



    @Test
    void deveRealizarLoginComSucesso() {

        String matricula = "123";
        String senha = "senha";
        String accessToken = "access-token";
        String refreshTokenValue = "refresh-token";

        AuthLoginRequest request =
                new AuthLoginRequest(matricula, senha);

        Usuario usuario = new Usuario();
        usuario.setId(String.valueOf(1L));

        CustomAuthentication authentication =
                new CustomAuthentication(usuario);

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setToken(refreshTokenValue);
        refreshToken.setUsuario(usuario);

        when(authenticationManager.authenticate(any()))
                .thenReturn(authentication);

        when(refreshTokenService.criarRefreshToken(usuario))
                .thenReturn(refreshToken);

        when(jwtUtils.generateTokenForUser(authentication))
                .thenReturn(accessToken);

        AuthLoginResponse response =
                authLoginService.login(request);

        assertEquals(accessToken, response.accessToken());
        assertEquals(refreshTokenValue, response.refreshToken());
    }
    @Test
    void deveFazerLogoutRevogandoRefreshToken() {

        RefreshTokenRequest request =
                new RefreshTokenRequest("1231231");

        authLoginService.logout(request);
        verify(refreshTokenService)
                .revogar("1231231");
    }

    @Test
    void deveGerarNovoAccessTokenAoFazerRefresh() {

        String refreshTokenValue = "refresh123";
        String accessTokenGerado = "access456";

        RefreshTokenRequest request =
                new RefreshTokenRequest(refreshTokenValue);

        Usuario usuario = new Usuario();
        usuario.setId(String.valueOf(1L));

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setToken(refreshTokenValue);
        refreshToken.setUsuario(usuario);

        when(refreshTokenService.validarERenovar(refreshTokenValue))
                .thenReturn(refreshToken);

        when(jwtUtils.generateTokenForUser(any()))
                .thenReturn(accessTokenGerado);

        AuthLoginResponse response =
                authLoginService.refresh(request);

        assertEquals(accessTokenGerado, response.accessToken());
        assertEquals(refreshTokenValue, response.refreshToken());
    }

}