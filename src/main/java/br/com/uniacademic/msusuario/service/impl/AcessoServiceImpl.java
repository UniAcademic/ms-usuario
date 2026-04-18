package br.com.uniacademic.msusuario.service.impl;

import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoAtualizRequest;
import br.com.uniacademic.msusuario.exception.RecursoNaoEncontradoException;
import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoResponse;
import br.com.uniacademic.msusuario.controller.dto.acesso.CreateAcessoRequest;
import br.com.uniacademic.msusuario.model.Acesso;
import br.com.uniacademic.msusuario.repository.AcessoRepository;
import br.com.uniacademic.msusuario.service.AcessoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AcessoServiceImpl implements AcessoService {

    private final AcessoRepository acessoRepository;

    @Override
    public AcessoResponse buscarPorId(final String id) {
        return this.acessoRepository.findById(id)
                .map(AcessoResponse::with)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Acesso não encontrado")
        );
    }

    @Override
    public AcessoResponse buscarPorAcesso(final String acesso) {
        return this.acessoRepository.findByAcesso(acesso.toUpperCase())
                .map(AcessoResponse::with)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Acesso não encontrado")
        );
    }

    @Override
    public Page<AcessoResponse> buscarTodos(final Pageable pageable) {
        return this.acessoRepository.findAll(pageable)
                .map(AcessoResponse::with);
    }

    @Override
    public AcessoResponse criar(final CreateAcessoRequest dto) {
        Acesso acesso = Acesso.novo(dto.acesso(), dto.descricao());
        return AcessoResponse.with(this.acessoRepository.save(acesso));
    }

    @Override
    public AcessoResponse atualizarAccesso(String id, AcessoAtualizRequest Resquest) {

        Acesso acesso = this.acessoRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("acesso não encontrado"));

        acesso.atualizarAcessso(
                Resquest.descricao(),
                Resquest.acesso()
        );

        acesso = acessoRepository.save(acesso);
        return AcessoResponse.with(acesso);
    }


}
