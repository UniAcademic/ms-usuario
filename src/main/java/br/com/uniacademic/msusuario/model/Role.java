package br.com.uniacademic.msusuario.model;

import br.com.uniacademic.msusuario.util.IdUtils;
import jakarta.persistence.*;

import java.util.Objects;
import java.util.Set;

@Entity(name = "Role")
@Table(name = "UC_ROLE")
public class Role {

    @Id
    @Column(name = "UCR_ID", nullable = false, length = 32)
    private String id;

    @Column(name = "UCR_ROLE", nullable = false, length = 50)
    private String role;

    @Column(name = "UCR_DESCRICAO", nullable = false, length = 500)
    private String desricao;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "UC_ROLE_ACESSO",
            joinColumns = @JoinColumn(name = "USRA_ROLE_ID", referencedColumnName = "UCR_ID", table = "UC_ROLE"),
            inverseJoinColumns = @JoinColumn(name = "USRA_ACESSO_ID", referencedColumnName = "UCA_ID", table = "UC_ACESSO")
    )
    private Set<Acesso> acessos;

    protected Role(){}

    protected Role(String id, String role, String desricao, Set<Acesso> acessos){
        this.id = id;
        this.role = role;
        this.desricao = desricao;
        this.acessos = acessos;
    }

    public static Role novo(
            final String role,
            final String desricao,
            final Set<Acesso> acessos
    ){
        String id = IdUtils.gerarUUID();
        return new Role(id, role, desricao, acessos);
    }

    public String getId() {
        return id;
    }

    public String getRole() {
        return role;
    }

    public String getDesricao() {
        return desricao;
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
}
