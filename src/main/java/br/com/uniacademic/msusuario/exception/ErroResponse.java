package br.com.uniacademic.msusuario.exception;

import java.time.LocalDateTime;

public record ErroResponse(
        LocalDateTime timesTamp,
        int status,
        String mensagem
) {
}
