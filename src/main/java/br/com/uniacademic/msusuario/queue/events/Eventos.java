package br.com.uniacademic.msusuario.queue.events;

import lombok.Getter;

@Getter
public enum Eventos {
    USUARIO_CRIADO("USUARIO_CRIADO");

    Eventos(String event) {
        this.event = event;
    }

    private final String event;
}
