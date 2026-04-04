package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.controller.dto.AuthLoginRequest;
import br.com.uniacademic.msusuario.controller.dto.AuthLoginResponse;
import br.com.uniacademic.msusuario.controller.dto.auth.RefreshTokenRequest;

public interface AuthLoginService {

    AuthLoginResponse login(AuthLoginRequest request);
    AuthLoginResponse refresh(RefreshTokenRequest request);
    void logout(RefreshTokenRequest request);
}
