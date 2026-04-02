package br.com.uniacademic.msusuario.service.impl;


import br.com.uniacademic.msusuario.controller.dto.AuthLoginRequest;
import br.com.uniacademic.msusuario.controller.dto.AuthLoginResponse;
import br.com.uniacademic.msusuario.model.RefreshToken;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.security.CustomAuthentication;
import br.com.uniacademic.msusuario.security.JwtUtils;
import br.com.uniacademic.msusuario.service.AuthLoginService;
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

    public AuthLoginResponse execute(AuthLoginRequest input){
        Authentication  authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                input.matricula(),
                                input.senha()
                        )
                );

        CustomAuthentication auth = (CustomAuthentication) authentication;
        Usuario usuario = auth.getUsuario();

        AuthLoginResponse jwtResponse = jwtUtils.generateTokenForUser(authentication);

        RefreshToken refreshToken = refreshTokenService.create(usuario);

        return new AuthLoginResponse(
                jwtResponse.matricula(),
                true,
                jwtResponse.created(),
                jwtResponse.expiration(),
                jwtResponse.accessToken(),
                refreshToken.getToken()
        );
    }
}
