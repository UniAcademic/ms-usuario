package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.controller.dto.AuthLoginInput;
import br.com.uniacademic.msusuario.controller.dto.AuthLoginResponse;

public interface AuthLoginService {

    AuthLoginResponse execute(AuthLoginInput input);
}
