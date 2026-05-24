package br.com.uniacademic.msusuario.model;

import br.com.uniacademic.msusuario.util.IdUtils;
import jakarta.persistence.*;

import java.util.*;

@Entity(name = "Role")
@Table(name = "UC_ROLE")
public class Role {

    @Id
    @Column(name = "UCR_ID", nullable = false, length = 32)
    private String id;

    @Column(name = "UCR_ROLE", nullable = false, length = 50)
    private String role;

    @Column(name = "UCR_DESCRICAO", nullable = false, length = 500)
    private String descricao;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "UC_ROLE_ACESSO",
            joinColumns = @JoinColumn(name = "USRA_ROLE_ID", referencedColumnName = "UCR_ID", table = "UC_ROLE"),
            inverseJoinColumns = @JoinColumn(name = "USRA_ACESSO_ID", referencedColumnName = "UCA_ID", table = "UC_ACESSO")
    )
    private Set<Acesso> acessos;

    protected Role(){}

    public Role(final String id, final String role, final String descricao){
        this.id = id;
        this.role = role;
        this.descricao = descricao;
        this.acessos = new HashSet<>();
    }

    public static Role novo(
            final String role,
            final String desricao
    ){
        String id = IdUtils.gerarUUID();
        return new Role(id, role, desricao);
    }

    public static Role with(
            final String id,
            final String role,
            final String descricao
    ){
        return new Role(id, role, descricao);
    }

    public String getId() {
        return id;
    }

    public String getRole() {
        return role;
    }

    public String getDescricao() {
        return descricao;
    }

    public Set<Acesso> getAcessos() {
        return acessos != null ? Collections.unmodifiableSet(acessos) : Collections.emptySet();
    }

    public void adicionarAcessos(final List<Acesso> acessos) {
        this.acessos.addAll(acessos);
    }

    public void removerAcessos(final List<Acesso> acessos) {
        this.acessos.removeAll(acessos);
    }

    public void setAcessos(Set<Acesso> acessos) {
        this.acessos = acessos;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Role role = (Role) o;
        return Objects.equals(getId(), role.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    public void atualizaRole(String role, String descricao) {
        if (role != null && !role.isBlank()) {
            this.role = role;
        }
        if (descricao != null && !descricao.isBlank()) {
            this.descricao = descricao;
        }
    }

}
