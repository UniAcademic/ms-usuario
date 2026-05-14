package br.com.uniacademic.msusuario.queue.events;

import lombok.Getter;

@Getter
public class Evento {

    private String event;

    public Evento(final String event) {
        this.event = event;
    }
}
