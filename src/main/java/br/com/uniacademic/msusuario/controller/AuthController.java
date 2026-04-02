package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.controller.api.AuthAPI;
import br.com.uniacademic.msusuario.controller.dto.AuthLogin.RefreshTokenRequest;
import br.com.uniacademic.msusuario.controller.dto.AuthLogin.RefreshTokenResponse;
import br.com.uniacademic.msusuario.controller.dto.AuthLoginRequest;
import br.com.uniacademic.msusuario.controller.dto.AuthLoginResponse;
import br.com.uniacademic.msusuario.model.RefreshToken;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.security.CustomAuthentication;
import br.com.uniacademic.msusuario.security.JwtUtils;
import br.com.uniacademic.msusuario.service.AuthLoginService;
import br.com.uniacademic.msusuario.service.impl.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
public class AuthController implements AuthAPI {

    private final AuthLoginService authLoginService;
    private final RefreshTokenService refreshTokenService;
    private final JwtUtils jwtUtils;

    @Override
    public ResponseEntity<AuthLoginResponse> login(AuthLoginRequest request) {
        AuthLoginResponse response = this.authLoginService.execute(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<RefreshTokenResponse> refresh(
            @RequestBody RefreshTokenRequest request
    ) {
        RefreshToken refresh = refreshTokenService.validate(request.refreshToken());

        Usuario usuario = refresh.getUsuario();

        Authentication auth = new CustomAuthentication(usuario);
        String newAccessToken = jwtUtils
                .generateTokenForUser(auth)
                .accessToken();

        return ResponseEntity.ok(
                new RefreshTokenResponse(
                        newAccessToken,
                        refresh.getToken()
                )
        );
    }

}
