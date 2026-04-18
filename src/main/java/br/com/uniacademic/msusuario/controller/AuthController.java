package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.controller.api.AuthAPI;
import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginRequest;
import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginResponse;
import br.com.uniacademic.msusuario.controller.dto.auth.RefreshTokenRequest;
import br.com.uniacademic.msusuario.service.AuthLoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController implements AuthAPI {

    private final AuthLoginService authLoginService;

    @Override
    public ResponseEntity<AuthLoginResponse> login(final AuthLoginRequest request) {
        AuthLoginResponse response = this.authLoginService.login(request);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<AuthLoginResponse> refresh(final RefreshTokenRequest request) {
        AuthLoginResponse response = this.authLoginService.refresh(request);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<Void> logout(final RefreshTokenRequest request) {
        this.authLoginService.logout(request);
        return ResponseEntity.noContent().build();
    }
}
