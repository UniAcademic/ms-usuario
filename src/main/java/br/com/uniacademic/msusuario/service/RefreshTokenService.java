package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.model.RefreshToken;
import br.com.uniacademic.msusuario.model.Usuario;

public interface RefreshTokenService {

    RefreshToken criarRefreshToken(final Usuario usuario);
    RefreshToken validarERenovar(final String tokenValue);
    void revogar(final String tokenValue);
}
