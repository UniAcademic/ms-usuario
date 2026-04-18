package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoAtualizRequest;
import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoResponse;
import br.com.uniacademic.msusuario.controller.dto.acesso.CreateAcessoRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AcessoService {

    AcessoResponse buscarPorId(String id);
    AcessoResponse buscarPorAcesso(String acesso);
    Page<AcessoResponse> buscarTodos(Pageable pageable);
    AcessoResponse criar(CreateAcessoRequest dto);
    AcessoResponse atualizarAccesso( String id, AcessoAtualizRequest Resquest );
}
