package br.com.uniacademic.msusuario.service.impl;


import br.com.uniacademic.msusuario.controller.dto.AuthLoginRequest;
import br.com.uniacademic.msusuario.controller.dto.AuthLoginResponse;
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

    public AuthLoginResponse execute(AuthLoginRequest input){
        Authentication  authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                input.matricula(),
                                input.senha()
                        )
                );

        return jwtUtils.generateTokenForUser(authentication);
    }
}
