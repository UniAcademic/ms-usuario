package br.com.uniacademic.msusuario.queue.publisher;

import br.com.uniacademic.msusuario.queue.events.Evento;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitOperations;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RabbitEventPublisher implements EventPublisher {

    @Value("${uc.rabbitmq.ms-usuario.exchange}")
    private String exchange;

    @Value("${uc.rabbitmq.ms-usuario.routing-key}")
    private String routingKey;

    private final RabbitOperations ops;

    @Override
    public <T extends Evento> void publish(T event) {
        this.ops.convertAndSend(this.exchange, this.routingKey, event);
    }
}
