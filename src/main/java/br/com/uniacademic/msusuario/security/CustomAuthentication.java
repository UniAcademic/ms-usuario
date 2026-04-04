package br.com.uniacademic.msusuario.security;

import br.com.uniacademic.msusuario.model.Usuario;
import lombok.Getter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;

@Getter
public class CustomAuthentication implements Authentication {

    private final Usuario usuario;
    private boolean authenticated;

    public CustomAuthentication(final Usuario usuario) {
        this.usuario = usuario;
        this.authenticated = true;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.usuario.getRoles().stream()
                .flatMap(role -> role.getAcessos().stream())
                .map(acesso -> new SimpleGrantedAuthority(acesso.getAcesso()))
                .toList();
    }

    @Override
    public Object getCredentials() {
        return null;
    }

    @Override
    public Object getDetails() {
        return this.usuario;
    }

    @Override
    public Object getPrincipal() {
        return this.usuario;
    }

    @Override
    public boolean isAuthenticated() {
        return this.authenticated;
    }

    @Override
    public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {
        this.authenticated = isAuthenticated;
    }

    @Override
    public String getName() {
        return this.usuario.getMatricula();
    }
}
