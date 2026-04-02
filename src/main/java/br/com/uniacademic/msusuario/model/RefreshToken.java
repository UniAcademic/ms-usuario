package br.com.uniacademic.msusuario.model;

import jakarta.persistence.*;
import lombok.Builder;

import java.time.Instant;

@Builder
@Entity
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(unique = true)
    private String token;

    private Instant expiration;

    private boolean revoked;

    @ManyToOne
    @JoinColumn(name = "usuario_ucu_id")
    private Usuario usuario;

    public RefreshToken() {
    }

    public RefreshToken(String id, String token, Instant expiration, boolean revoked, Usuario usuario) {
        this.id = id;
        this.token = token;
        this.expiration = expiration;
        this.revoked = revoked;
        this.usuario = usuario;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Instant getExpiration() {
        return expiration;
    }

    public void setExpiration(Instant expiration) {
        this.expiration = expiration;
    }

    public boolean isRevoked() {
        return revoked;
    }

    public void setRevoked(boolean revoked) {
        this.revoked = revoked;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
