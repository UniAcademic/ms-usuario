package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.controller.api.AuthAPI;
import br.com.uniacademic.msusuario.controller.dto.AuthLoginRequest;
import br.com.uniacademic.msusuario.controller.dto.AuthLoginResponse;
import br.com.uniacademic.msusuario.service.AuthLoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
public class AuthController implements AuthAPI {

    private final AuthLoginService authLoginService;

    @Override
    public ResponseEntity<AuthLoginResponse> login(AuthLoginRequest request) {
        AuthLoginResponse response = this.authLoginService.execute(request);
        return ResponseEntity.ok(response);
    }

}
