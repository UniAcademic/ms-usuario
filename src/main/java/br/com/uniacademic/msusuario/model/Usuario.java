package br.com.uniacademic.msusuario.model;

import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import br.com.uniacademic.msusuario.util.IdUtils;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity(name = "Usuario")
@Table(name = "UC_USUARIO")
public class Usuario {

    @Id
    @Column(name = "UCU_ID", nullable = false, unique = true, length = 32)
    private String id;

    @Column(name = "UCU_MATRICULA", nullable = false, unique = true, length = 8)
    private String matricula;

    @Column(name = "UCU_SENHA", nullable = false, length = 254)
    private String senha;

    @Column(name = "UCU_EMAIL", nullable = false, length = 254, unique = true)
    private String email;

    @Column(name = "UCU_CELULAR", length = 11)
    private String celular;

    @Column(name = "UCU_NOME", nullable = false, length = 254)
    private String nome;

    @Column(name = "UCU_TIPO_USUARIO", nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    private TipoUsuario tipoUsuario;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "UC_USER_ROLE",
            joinColumns = @JoinColumn(name = "USUR_USER_ID", referencedColumnName = "UCU_ID", table = "UC_USUARIO"),
            inverseJoinColumns = @JoinColumn(name = "USUR_ROLE_ID", referencedColumnName = "UCR_ID", table = "UC_ROLE")
    )
    private Set<Role> roles;

    @Column(name = "UCU_DATA_CRIACAO", nullable = false)
    private Instant dataCriacao;

    public Usuario(){}

    protected Usuario(String id, String matricula, String senha, String email, String celular, String nome, Instant dataCriacao, TipoUsuario tipoUsuario, Set<Role> roles) {
        this.id = id;
        this.matricula = matricula;
        this.senha = senha;
        this.email = email;
        this.celular = celular;
        this.nome = nome;
        this.tipoUsuario = tipoUsuario;
        this.dataCriacao = dataCriacao;
        this.roles = roles;
    }

    public Usuario(String id, String matricula, String senha,
                   String email, String celular, String nome) {
        this.id = id;
        this.matricula = matricula;
        this.senha = senha;
        this.email = email;
        this.celular = celular;
        this.nome = nome;
        this.roles = new HashSet<>();
    }
    public static Usuario novo(
            final String matricula,
            final String senha,
            final String email,
            final String celular,
            final String nome,
            final TipoUsuario tipoUsuario,
            final Set<Role> roles
    ){
        String id = IdUtils.gerarUUID();
        return new Usuario(id, matricula, senha, email, celular, nome, Instant.now(),tipoUsuario, roles);
    }

    public String getId() {
        return id;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getSenha() {
        return senha;
    }

    public String getEmail() {
        return email;
    }

    public String getCelular() {
        return celular;
    }

    public String getNome() {
        return nome;
    }

    public Instant getDataCriacao() {
        return dataCriacao;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(id, usuario.id) && Objects.equals(matricula, usuario.matricula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, matricula);
    }

    public void atualizarDados(String email, String celular, String nome) {
        if (email != null && !email.isBlank()) {
            this.email = email;
        }
        if (celular != null && !celular.isBlank()) {
            this.celular = celular;
        }
        if (nome != null && !nome.isBlank()) {
            this.nome = nome;
        }
    }
}

