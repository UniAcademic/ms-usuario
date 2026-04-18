package br.com.uniacademic.msusuario.security;

import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomAuthenticationProvider implements AuthenticationProvider {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Authentication authenticate(final Authentication authentication) throws AuthenticationException {
        String username = authentication.getName();
        String passwordInput = authentication.getCredentials().toString();

        Usuario usuario = this.usuarioRepository.findByMatriculaComAcessos(username)
                .orElseThrow(() -> new UsernameNotFoundException("Matricula ou senha incorretos."));

        boolean correctPassword = this.passwordEncoder.matches(passwordInput, usuario.getSenha());

        if (correctPassword){
            return new CustomAuthentication(usuario);
        }

        throw new UsernameNotFoundException("Matricula ou senha incorretos.");
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.isAssignableFrom(UsernamePasswordAuthenticationToken.class);
    }
}
