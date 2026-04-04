package br.com.uniacademic.msusuario.job;

import br.com.uniacademic.msusuario.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Slf4j
@Component
@RequiredArgsConstructor
public class RefreshTokenCleanupJob {

    private final RefreshTokenRepository refreshTokenRepository;

    //TODO: TESTAR JOB DE EXCLUSÃO
    @Transactional
    @Scheduled(cron = "${uc.auth.refresh-token.cleanup-cron}")
    public void limparTokensObsoletos() {
        log.info("Iniciando limpeza de refresh tokens obsoletos...");

        int deletados = refreshTokenRepository.deletarRevogadosEExpirados(Instant.now());

        log.info("Limpeza concluída. {} token(s) removido(s).", deletados);
    }
}
