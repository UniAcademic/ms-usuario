package br.com.uniacademic.msusuario.queue.consumer;

import br.com.uniacademic.msusuario.queue.events.UsuarioAtualizadoEvento;
import br.com.uniacademic.msusuario.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class RabbitEventConsumer {

    private final UsuarioRepository usuarioRepository;

    @RabbitListener(queues = "${uc.rabbitmq.ms-tipo-usuario.queue}")
    @Transactional
    public void consume(@Payload UsuarioAtualizadoEvento event) {
        log.info("Recebendo evento de atualização de usuario ID: {}", event.getId());

        this.usuarioRepository.findById(event.getId()).ifPresentOrElse(usuario -> {
            usuario.atualizarDados(event.getEmail(), event.getCelular(), event.getNome());
            this.usuarioRepository.save(usuario);
            log.info("Usuário atualizado ID: {}", usuario.getId());
        }, () -> log.warn("Usuário não encontrado para atualização pelo evento ID: {}", event.getId()));
    }
}
