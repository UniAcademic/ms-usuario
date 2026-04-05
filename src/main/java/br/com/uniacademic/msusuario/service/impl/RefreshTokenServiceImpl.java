package br.com.uniacademic.msusuario.service.impl;

import br.com.uniacademic.msusuario.Exception.TokenInvalidoException;
import br.com.uniacademic.msusuario.model.RefreshToken;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.repository.RefreshTokenRepository;
import br.com.uniacademic.msusuario.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${uc.auth.refresh-token.expiration-time}")
    private Long expirationTimeMs;

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    @Transactional
    public RefreshToken criarRefreshToken(final Usuario usuario) {
        this.refreshTokenRepository.revogarTodosDoUsuario(usuario.getId());

        String tokenValue = gerarTokenOpaco();
        Instant expiracao = Instant.now().plusMillis(this.expirationTimeMs);

        RefreshToken refreshToken = RefreshToken.novo(tokenValue, usuario, expiracao);
        return this.refreshTokenRepository.save(refreshToken);
    }

    @Transactional
    public RefreshToken validarERenovar(final String tokenValue) {
        RefreshToken refreshToken = getTokenComUsuario(tokenValue);

        if (refreshToken.isExpirado()) {
            refreshToken.revogar();
            this.refreshTokenRepository.save(refreshToken);
            throw new TokenInvalidoException("Refresh token expirado. Faça login novamente.");
        }
        refreshToken.revogar();
        this.refreshTokenRepository.save(refreshToken);

        return criarRefreshToken(refreshToken.getUsuario());
    }

    @Transactional
    public void revogar(final String tokenValue) {
        RefreshToken refreshToken = getTokenComUsuario(tokenValue);

        if (refreshToken.isExpirado()) {
            refreshToken.revogar();
            this.refreshTokenRepository.save(refreshToken);
            throw new TokenInvalidoException("Refresh token expirado. Faça login novamente.");
        }
        refreshToken.revogar();
        this.refreshTokenRepository.save(refreshToken);
    }

    private RefreshToken getTokenComUsuario(final String tokenValue) {
        return this.refreshTokenRepository
                .findValidTokenComUsuario(tokenValue)
                .orElseThrow(() -> new TokenInvalidoException("Refresh token inválido ou revogado."));
    }

    private String gerarTokenOpaco() {
        byte[] bytes = new byte[191];
        SECURE_RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }
}