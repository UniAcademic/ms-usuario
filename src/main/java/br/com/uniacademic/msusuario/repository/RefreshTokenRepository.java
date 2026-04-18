package br.com.uniacademic.msusuario.repository;

import br.com.uniacademic.msusuario.model.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, String> {

    @Query("""
        SELECT rt FROM RefreshToken rt
        JOIN FETCH rt.usuario u
        JOIN FETCH u.roles r
        JOIN FETCH r.acessos
        WHERE rt.token = :token AND rt.revogado = false
    """)
    Optional<RefreshToken> findValidTokenComUsuario(String token);

    @Modifying
    @Query("UPDATE RefreshToken rt SET rt.revogado = true WHERE rt.usuario.id = :usuarioId AND rt.revogado = false")
    void revogarTodosDoUsuario(String usuarioId);

    @Modifying
    @Query("""
        DELETE FROM RefreshToken rt
        WHERE rt.revogado = true OR rt.expiracao < :agora
    """)
    int deletarRevogadosEExpirados(Instant agora);
}