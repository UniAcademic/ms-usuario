package br.com.uniacademic.msusuario.security;

import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.repository.UsuarioRepository;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@RequiredArgsConstructor
public class AuthTokenFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;
    private final UsuarioRepository usuarioRepository;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws IOException {
        try {
            String jwt = parseJwt(request);
            if (StringUtils.hasText(jwt) && this.jwtUtils.validateToken(jwt)){
                String username = this.jwtUtils.getUsernameFromToken(jwt);
                Usuario usuario = this.usuarioRepository.findByMatriculaComAcessos(username)
                        .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
                List<SimpleGrantedAuthority> authorities = usuario.getRoles().stream()
                        .flatMap(role -> role.getAcessos().stream())
                        .map(acesso -> new SimpleGrantedAuthority(acesso.getAcesso()))
                        .toList();

                var auth = new UsernamePasswordAuthenticationToken(usuario, null, authorities);
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
            filterChain.doFilter(request, response);
        }catch (JwtException e){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write(e.getMessage() +" : Token inválido ou expirado, faça login e tente novamente!");
        }catch (Exception e){
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("Internal server error");
        }
    }

    private String parseJwt(HttpServletRequest request){
        String authHeader = request.getHeader("Authorization");
        if (StringUtils.hasText(authHeader) && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }
        return null;
    }
}
