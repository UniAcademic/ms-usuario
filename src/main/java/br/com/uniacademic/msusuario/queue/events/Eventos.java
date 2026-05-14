package br.com.uniacademic.msusuario.queue.events;

import lombok.Getter;

@Getter
public enum Eventos {
    USUARIO_CRIADO("USUARIO_CRIADO"),
    USUARIO_ATUALIZADO("USUARIO_ATUALIZADO");

    Eventos(String event) {
        this.event = event;
    }

    private final String event;
}
