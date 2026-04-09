package br.com.uniacademic.msusuario.queue.events;

import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import lombok.Getter;

@Getter
public class UsuarioCriadoEvento extends Evento {

    private String id;
    private String matricula;
    private String email;
    private String celular;
    private String nome;
    private TipoUsuario tipoUsuario;

    public UsuarioCriadoEvento(final Eventos event, final Usuario usuario) {
        super(event.getEvent());
        this.id = usuario.getId();
        this.matricula = usuario.getMatricula();
        this.email = usuario.getEmail();
        this.celular = usuario.getCelular();
        this.nome = usuario.getNome();
        this.tipoUsuario = usuario.getTipoUsuario();
    }
}
