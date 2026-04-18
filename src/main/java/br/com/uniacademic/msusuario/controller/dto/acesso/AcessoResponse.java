package br.com.uniacademic.msusuario.controller.dto.acesso;

import br.com.uniacademic.msusuario.model.Acesso;

public record AcessoResponse(
        String id,
        String acesso,
        String descricao
) {
    public static AcessoResponse with(Acesso acesso){
        return new AcessoResponse(acesso.getId(), acesso.getAcesso(), acesso.getDescricao());
    }
}
