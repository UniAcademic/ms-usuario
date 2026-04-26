package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.controller.api.UsuarioAPI;
import br.com.uniacademic.msusuario.controller.dto.PageResponse;
import br.com.uniacademic.msusuario.controller.dto.usuario.AtualizarUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.CreateUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioFiltro;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioResponse;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class UsuarioController implements UsuarioAPI {

    private final UsuarioService usuarioService;

    @Override
    public ResponseEntity<UsuarioResponse> criar(final CreateUsuarioRequest request) {
        UsuarioResponse response = this.usuarioService.criar(request);
        return ResponseEntity.created(URI.create("/api/v1/usuarios/" + response.id())).body(response);
    }

    @Override
    public ResponseEntity<UsuarioResponse> buscarPorMatricula(final String matricula) {
       UsuarioResponse response = this.usuarioService.buscarPorMatricula(matricula);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity <PageResponse<UsuarioResponse>> buscarTodos(UsuarioFiltro usuarioFiltro ,final Pageable pageable) {
        Page<UsuarioResponse> pageResponse = this.usuarioService.buscarTodos(usuarioFiltro,pageable);
        return ResponseEntity.ok(PageResponse.of(pageResponse));
    }

    @Override
    public ResponseEntity<UsuarioResponse> buscarPorId(final String id){
        UsuarioResponse response = this.usuarioService.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<UsuarioResponse> atualizar(final String id, AtualizarUsuarioRequest dto){
        UsuarioResponse response = this.usuarioService.atualizarUsuario(id,dto);
        return ResponseEntity.ok(response);
    }
}