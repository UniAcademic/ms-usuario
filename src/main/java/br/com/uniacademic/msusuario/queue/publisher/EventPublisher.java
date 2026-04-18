package br.com.uniacademic.msusuario.queue.publisher;

import br.com.uniacademic.msusuario.queue.events.Evento;

public interface EventPublisher {

    <T extends Evento> void publish(T event);
}
