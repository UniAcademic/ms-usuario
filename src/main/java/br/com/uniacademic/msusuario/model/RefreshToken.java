package br.com.uniacademic.msusuario.model;

import br.com.uniacademic.msusuario.util.IdUtils;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.Objects;

@Entity(name = "RefreshToken")
@Table(name = "UC_REFRESH_TOKEN")
public class RefreshToken {

    @Id
    @Column(name = "UCRT_ID", nullable = false, length = 32)
    private String id;

    @Column(name = "UCRT_TOKEN", nullable = false, unique = true)
    private String token;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UCRT_USUARIO_ID", referencedColumnName = "UCU_ID", nullable = false)
    private Usuario usuario;

    @Column(name = "UCRT_EXPIRACAO", nullable = false)
    private Instant expiracao;

    @Column(name = "UCRT_REVOGADO", nullable = false)
    private boolean revogado;

    @Column(name = "UCRT_DATA_CRIACAO", nullable = false)
    private Instant dataCriacao;

    public RefreshToken() {}

    protected RefreshToken(final String id, final String token, final Usuario usuario, final Instant expiracao) {
        this.id = id;
        this.token = token;
        this.usuario = usuario;
        this.expiracao = expiracao;
        this.revogado = false;
        this.dataCriacao = Instant.now();
    }

    public static RefreshToken novo(final String token, final Usuario usuario, final Instant expiracao) {
        return new RefreshToken(IdUtils.gerarUUID(), token, usuario, expiracao);
    }

    public void revogar() {
        this.revogado = true;
    }

    public boolean isExpirado() {
        return Instant.now().isAfter(this.expiracao);
    }

    public String getId() {
        return id;
    }

    public String getToken() {
        return token;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Instant getExpiracao() {
        return expiracao;
    }

    public boolean isRevogado() {
        return revogado;
    }

    public Instant getDataCriacao() {
        return dataCriacao;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RefreshToken that = (RefreshToken) o;
        return Objects.equals(getId(), that.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }
}
