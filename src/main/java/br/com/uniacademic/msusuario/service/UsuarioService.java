package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.controller.dto.usuario.AtualizarUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.CreateUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioResponse;

import java.util.List;

public interface UsuarioService {

    UsuarioResponse criar(CreateUsuarioRequest dto);

    UsuarioResponse buscarPorMatricula(String matricula);

    List<UsuarioResponse>buscarTodos();

    UsuarioResponse buscarPorId(String id);

    UsuarioResponse atualizarUsuario(String id, AtualizarUsuarioRequest dto);
}
