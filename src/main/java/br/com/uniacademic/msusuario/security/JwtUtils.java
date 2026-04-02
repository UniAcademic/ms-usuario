package br.com.uniacademic.msusuario.security;

import br.com.uniacademic.msusuario.controller.dto.AuthLoginResponse;
import br.com.uniacademic.msusuario.model.Role;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.List;

@Component
public class JwtUtils {

    @Value("${uc.auth.jwt.secret}")
    private String jwtSecret;

    @Value("${uc.auth.jwt.expiration-time}")
    private Long jwtExpirationTime;

    private SecretKey secretKey;

    @PostConstruct
    public void init() {
        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(this.jwtSecret));
    }

    public AuthLoginResponse generateTokenForUser(Authentication authentication){
        CustomAuthentication principal = (CustomAuthentication) authentication;

        List<String> roles = principal.getUsuario().getRoles().stream()
                .map(Role::getRole)
                .toList();

        List<String> authorities = principal.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        Instant now = Instant.now();
        Instant validity = now.plusMillis(this.jwtExpirationTime);

        String jwt = Jwts.builder()
                .subject(principal.getName())
                .claim("id", principal.getUsuario().getId())
                .claim("roles", roles)
                .claim("authorities", authorities)
                .issuedAt(Date.from(now))
                .expiration(Date.from(validity))
                .signWith(this.secretKey)
                .compact();

        return new AuthLoginResponse(
                principal.getName(),
                Boolean.TRUE,
                now,
                validity,
                jwt,
                null
        );
    }

    public String getUsernameFromToken(final String token){
        return Jwts.parser()
                .verifyWith(this.secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean validateToken(final String token){
        try {
            Jwts.parser()
                    .verifyWith(this.secretKey)
                    .build()
                    .parseSignedClaims(token);
            return true;
        }catch (JwtException | IllegalArgumentException e){
            return false;
        }
    }
}
