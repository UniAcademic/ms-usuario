package br.com.uniacademic.msusuario.model;

import br.com.uniacademic.msusuario.util.IdUtils;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Objects;

@Entity(name = "Acesso")
@Table(name = "UC_ACESSO")
public class Acesso {

    @Id
    @Column(name = "UCA_ID", nullable = false, unique = true, length = 32)
    private String id;

    @Column(name = "UCA_ACESSO", nullable = false, length = 50)
    private String acesso;

    @Column(name = "UCA_DESCRICAO", nullable = false, length = 500)
    private String descricao;

    public Acesso(){}

    protected Acesso(String id, String acesso, String descricao) {
        this.id = id;
        this.acesso = acesso;
        this.descricao = descricao;
    }

    public static Acesso novo(
            final String acesso,
            final String desricao
    ){
        String id = IdUtils.gerarUUID();
        return new Acesso(id, acesso, desricao);
    }

    public static Acesso with(
            final String id,
            final String acesso,
            final String descricao
    ){
        return new Acesso(id, acesso, descricao);
    }

    public String getId() {
        return id;
    }

    public String getAcesso() {
        return acesso;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setAcesso(String acesso) {
        this.acesso = acesso;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Acesso acesso = (Acesso) o;
        return Objects.equals(getId(), acesso.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    public void atualizarAcessso(String  descricao,String acesso) {
        if (descricao != null && !descricao.isBlank()) {
            this.descricao = descricao;
        }
        if (acesso != null && !acesso.isBlank()) {
            this.acesso = acesso;
        }

    }
}
