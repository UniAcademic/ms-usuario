package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.controller.dto.usuario.AtualizarUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.CreateUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioFiltro;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UsuarioService {

    UsuarioResponse criar(CreateUsuarioRequest dto);

    UsuarioResponse buscarPorMatricula(String matricula);

    Page<UsuarioResponse> buscarTodos(UsuarioFiltro usuarioFiltro, Pageable pageable);

    UsuarioResponse buscarPorId(String id);

    UsuarioResponse atualizarUsuario(String id, AtualizarUsuarioRequest dto);
}
