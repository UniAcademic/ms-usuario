package br.com.uniacademic.msusuario.Exception;

import java.time.LocalDateTime;

public record ErroResponse(
        LocalDateTime timesTamp,
        int status,
        String mensagem
) {
}
