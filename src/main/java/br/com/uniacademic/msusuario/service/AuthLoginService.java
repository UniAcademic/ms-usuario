package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.controller.dto.AuthLoginRequest;
import br.com.uniacademic.msusuario.controller.dto.AuthLoginResponse;

public interface AuthLoginService {

    AuthLoginResponse execute(AuthLoginRequest input);
}
