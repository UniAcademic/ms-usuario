package br.com.uniacademic.msusuario.service.impl;

import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginRequest;
import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginResponse;
import br.com.uniacademic.msusuario.controller.dto.auth.RefreshTokenRequest;
import br.com.uniacademic.msusuario.model.RefreshToken;
import br.com.uniacademic.msusuario.security.CustomAuthentication;
import br.com.uniacademic.msusuario.security.JwtUtils;
import br.com.uniacademic.msusuario.service.AuthLoginService;
import br.com.uniacademic.msusuario.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthLoginServiceImpl implements AuthLoginService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final RefreshTokenService refreshTokenService;

    public AuthLoginResponse login(final AuthLoginRequest request){
        Authentication authentication = this.authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.matricula(), request.senha())
        );
        CustomAuthentication principal = (CustomAuthentication) authentication;

        RefreshToken refreshToken = this.refreshTokenService.criarRefreshToken(principal.getUsuario());
        String accessToken = this.jwtUtils.generateTokenForUser(authentication);

        return new AuthLoginResponse(accessToken, refreshToken.getToken());
    }

    @Override
    public AuthLoginResponse refresh(final RefreshTokenRequest request) {
        RefreshToken refreshToken = this.refreshTokenService.validarERenovar(request.refreshToken());

        CustomAuthentication authentication = new CustomAuthentication(refreshToken.getUsuario());

        String accessToken = this.jwtUtils.generateTokenForUser(authentication);

        return new AuthLoginResponse(accessToken, refreshToken.getToken());
    }

    @Override
    public void logout(RefreshTokenRequest request) {
        this.refreshTokenService.revogar(request.refreshToken());
    }
}
