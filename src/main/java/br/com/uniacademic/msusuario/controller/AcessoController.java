package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.controller.api.AcessoAPI;
import br.com.uniacademic.msusuario.controller.dto.PageResponse;
import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoAtualizRequest;
import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoResponse;
import br.com.uniacademic.msusuario.controller.dto.acesso.CreateAcessoRequest;
import br.com.uniacademic.msusuario.service.AcessoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequiredArgsConstructor
public class AcessoController implements AcessoAPI {

    private final AcessoService acessoService;

    @Override
    public ResponseEntity<AcessoResponse> criar(final CreateAcessoRequest request) {
        AcessoResponse response = this.acessoService.criar(request);
        return ResponseEntity.created(URI.create("/api/v1/acessos/" + response.id()))
                .body(response);
    }

    @Override
    public ResponseEntity<PageResponse<AcessoResponse>> buscarTodos(final Pageable pageable) {
        Page<AcessoResponse> page = this.acessoService.buscarTodos(pageable);
        return ResponseEntity.ok(PageResponse.of(page));
    }

    @Override
    public ResponseEntity<AcessoResponse> buscarPorId(final String id) {
        AcessoResponse response = this.acessoService.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<AcessoResponse> buscarPorAcesso(final String acesso) {
        AcessoResponse response = this.acessoService.buscarPorAcesso(acesso);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<AcessoResponse> atualizarAcesso(final String id, final AcessoAtualizRequest request) {
        AcessoResponse response = this.acessoService.atualizarAccesso(id,request);
        return ResponseEntity.ok(response);
    }
}
