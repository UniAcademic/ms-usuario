package br.com.uniacademic.msusuario.service.impl;

import br.com.uniacademic.msusuario.controller.dto.usuario.AtualizarUsuarioRequest;
import br.com.uniacademic.msusuario.exception.BadRequestException;
import br.com.uniacademic.msusuario.exception.RecursoNaoEncontradoException;
import br.com.uniacademic.msusuario.controller.dto.usuario.CreateUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioResponse;
import br.com.uniacademic.msusuario.model.Role;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.queue.events.Eventos;
import br.com.uniacademic.msusuario.queue.events.UsuarioCriadoEvento;
import br.com.uniacademic.msusuario.queue.publisher.EventPublisher;
import br.com.uniacademic.msusuario.repository.RoleRepository;
import br.com.uniacademic.msusuario.repository.UsuarioRepository;
import br.com.uniacademic.msusuario.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RoleRepository roleRepository;
    private final EventPublisher eventPublisher;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UsuarioResponse criar(final CreateUsuarioRequest dto) {

        Long numero = usuarioRepository.gerarProximaMatricula();

        String matricula = String.format("%08d", numero);

        Set<Role> roles =  dto.roles().stream()
                .map(role -> this.roleRepository.findByRole(role.role().toUpperCase())
                        .orElseThrow(()-> new BadRequestException("role não encontrada: "+ role.role())))
                .collect(Collectors.toSet());

        Usuario usuario = Usuario.novo(
                matricula, this.passwordEncoder.encode(dto.senha()), dto.email(), dto.celular(), dto.nome(), dto.tipoUsuario(),roles);

        this.usuarioRepository.save(usuario);
        this.eventPublisher.publish(new UsuarioCriadoEvento(Eventos.USUARIO_CRIADO, usuario));
        return UsuarioResponse.with(usuario);
    }

    public UsuarioResponse buscarPorMatricula(final String matricula) {
        return this.usuarioRepository.findByMatricula(matricula)
                .map(UsuarioResponse::with)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
    }

    public UsuarioResponse buscarPorId(final String id) {
        return this.usuarioRepository.findById(id)
                .map(UsuarioResponse::with)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
    }

    public List<UsuarioResponse> buscarTodos() {
        List<Usuario> usuarios = this.usuarioRepository.findAll();

        if (usuarios.isEmpty()){
            throw  new RecursoNaoEncontradoException("Nenhum usuário encontrado");
        }
        return usuarios.stream()
                .map(UsuarioResponse::with)
                .toList();
    }

    public UsuarioResponse atualizarUsuario(String id, AtualizarUsuarioRequest dto) {
        Usuario usuario = this.usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        usuario.atualizarDados(
                dto.email(),
                dto.celular(),
                dto.nome()
        );

        usuario = usuarioRepository.save(usuario);
        return UsuarioResponse.with(usuario);
    }

}
