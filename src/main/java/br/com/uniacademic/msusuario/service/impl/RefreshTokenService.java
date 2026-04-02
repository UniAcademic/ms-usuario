package br.com.uniacademic.msusuario.service.impl;

import br.com.uniacademic.msusuario.model.RefreshToken;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository repository;

    public RefreshToken create(Usuario usuario) {
        RefreshToken token = RefreshToken.builder()
                .token(UUID.randomUUID().toString())
                .usuario(usuario) //caluculos dos  7 dias 7 * 24 * 60 * 60
                .expiration(Instant.now().plusSeconds(5*60))
                .revoked(false)
                .build();

        return repository.save(token);
    }

    public RefreshToken validate(String token) {
        RefreshToken refresh = repository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Refresh token inválido"));

        if (refresh.isRevoked() || refresh.getExpiration().isBefore(Instant.now())) {
            throw new RuntimeException("Refresh token expirado ou revogado");
        }

        return refresh;
    }
}