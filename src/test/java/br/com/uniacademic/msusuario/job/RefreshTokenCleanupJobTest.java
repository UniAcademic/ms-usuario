package br.com.uniacademic.msusuario.job;

import br.com.uniacademic.msusuario.repository.RefreshTokenRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RefreshTokenCleanupJobTest {

    @Mock
    private RefreshTokenRepository refreshTokenRepository;

    @InjectMocks
    private RefreshTokenCleanupJob refreshTokenCleanupJob;

    @Test
    void executeJob() {
        when(this.refreshTokenRepository.deletarRevogadosEExpirados(any(Instant.class)))
                .thenReturn(5);

        this.refreshTokenCleanupJob.execute();

        verify(refreshTokenRepository, times(1)).deletarRevogadosEExpirados(any(Instant.class));
    }
}
