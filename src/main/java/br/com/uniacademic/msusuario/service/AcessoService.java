package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoAtualizRequest;
import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoResponse;
import br.com.uniacademic.msusuario.controller.dto.acesso.CreateAcessoRequest;

import java.util.List;

public interface AcessoService {

    AcessoResponse buscarPorId(String id);
    AcessoResponse buscarPorAcesso(String acesso);
    List<AcessoResponse> buscarTodos();
    AcessoResponse criar(CreateAcessoRequest dto);
    AcessoResponse atualizarAccesso( String id, AcessoAtualizRequest Resquest );
}
