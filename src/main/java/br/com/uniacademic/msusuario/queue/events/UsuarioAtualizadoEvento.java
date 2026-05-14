package br.com.uniacademic.msusuario.queue.events;

import lombok.Getter;

@Getter
public class UsuarioAtualizadoEvento extends Evento {

    private String id;
    private String email;
    private String celular;
    private String nome;

    public UsuarioAtualizadoEvento(final Eventos event, final String id, final String email, final String celular, final String nome) {
        super(event.getEvent());
        this.id = id;
        this.email = email;
        this.celular = celular;
        this.nome = nome;
    }
}
