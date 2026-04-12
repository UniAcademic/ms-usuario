package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.exception.TokenInvalidoException;
import br.com.uniacademic.msusuario.model.RefreshToken;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.repository.RefreshTokenRepository;
import br.com.uniacademic.msusuario.service.impl.RefreshTokenServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.Instant;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RefreshTokenServiceImplTest {

    @Mock
    private RefreshTokenRepository refreshTokenRepository;

    @InjectMocks
    private RefreshTokenServiceImpl refreshTokenService;

    @Test
    void deveCriarNovoRefreshToken() {

        Usuario usuario = new Usuario();
        usuario.setId(String.valueOf(1L));

        RefreshToken tokenSalvo =
                RefreshToken.novo("token", usuario, Instant.now().plusSeconds(60));

        ReflectionTestUtils.setField(
                refreshTokenService,
                "expirationTimeMs",
                60000L
        );

        when(refreshTokenRepository.save(any()))
                .thenReturn(tokenSalvo);

        RefreshToken result =
                refreshTokenService.criarRefreshToken(usuario);

        verify(refreshTokenRepository)
                .revogarTodosDoUsuario(String.valueOf(1L));

        verify(refreshTokenRepository)
                .save(any());

        assertNotNull(result);
    }


    @Test
    void deveValidarERenovarToken() {

        Usuario usuario = new Usuario();
        usuario.setId(String.valueOf(1L));

        RefreshToken tokenAtual =
                RefreshToken.novo("token", usuario, Instant.now().plusSeconds(60));

        RefreshToken novoToken =
                RefreshToken.novo("novo", usuario, Instant.now().plusSeconds(60));

        ReflectionTestUtils.setField(
                refreshTokenService,
                "expirationTimeMs",
                60000L
        );

        when(refreshTokenRepository.findValidTokenComUsuario("token"))
                .thenReturn(Optional.of(tokenAtual));

        when(refreshTokenRepository.save(any()))
                .thenReturn(tokenAtual)
                .thenReturn(novoToken);

        RefreshToken result =
                refreshTokenService.validarERenovar("token");

        verify(refreshTokenRepository, atLeastOnce())
                .save(any());

        assertNotNull(result);
    }

    @Test
    void deveLancarExcecaoQuandoTokenExpirado() {

        Usuario usuario = new Usuario();
        usuario.setId(String.valueOf(1L));

        RefreshToken token =
                RefreshToken.novo("token", usuario, Instant.now().minusSeconds(10));

        when(refreshTokenRepository.findValidTokenComUsuario("token"))
                .thenReturn(Optional.of(token));

        assertThrows(
                TokenInvalidoException.class,
                () -> refreshTokenService.validarERenovar("token")
        );
    }


    @Test
    void deveRevogarToken() {

        Usuario usuario = new Usuario();
        usuario.setId(String.valueOf(1L));

        RefreshToken token =
                RefreshToken.novo("token", usuario, Instant.now().plusSeconds(60));

        when(refreshTokenRepository.findValidTokenComUsuario("token"))
                .thenReturn(Optional.of(token));

        refreshTokenService.revogar("token");

        verify(refreshTokenRepository)
                .save(token);
    }

    @Test
    void revogarTokenIsExpiredTokenInvalidoException() {
        RefreshToken token = mock(RefreshToken.class);

        when(refreshTokenRepository.findValidTokenComUsuario("token"))
                .thenReturn(Optional.of(token));
        when(token.isExpirado()).thenReturn(true);

        assertThrows(
                TokenInvalidoException.class,
                () -> refreshTokenService.revogar("token")
        );

        verify(refreshTokenRepository).save(token);
    }

    @Test
    void deveLancarExcecaoQuandoTokenNaoExiste() {

        when(refreshTokenRepository.findValidTokenComUsuario("token"))
                .thenReturn(Optional.empty());

        assertThrows(
                TokenInvalidoException.class,
                () -> refreshTokenService.revogar("token")
        );
    }
}