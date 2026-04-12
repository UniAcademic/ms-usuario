package br.com.uniacademic.msusuario.queue;

import br.com.uniacademic.msusuario.queue.events.Evento;
import br.com.uniacademic.msusuario.queue.publisher.RabbitEventPublisher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitOperations;
import org.springframework.test.util.ReflectionTestUtils;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RabbitEventPublisherTest {

    @Mock
    private RabbitOperations ops;

    @InjectMocks
    private RabbitEventPublisher rabbitEventPublisher;

    private static final String EXCHANGE = "uc.exchange";
    private static final String ROUTING_KEY = "uc.routing-key";

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(this.rabbitEventPublisher, "exchange", EXCHANGE);
        ReflectionTestUtils.setField(this.rabbitEventPublisher, "routingKey", ROUTING_KEY);
    }

    @Test
    void devePublicarEvento() {
        Evento evento = mock(Evento.class);

        this.rabbitEventPublisher.publish(evento);

        verify(this.ops, times(1)).convertAndSend(EXCHANGE, ROUTING_KEY, evento);
    }
}
