package br.com.uniacademic.msusuario.repository;

import br.com.uniacademic.msusuario.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String>, JpaSpecificationExecutor<Usuario> {

    Optional<Usuario> findByMatricula(String matricula);

    @Query("""
                SELECT u FROM Usuario u
                LEFT JOIN FETCH u.roles r
                LEFT JOIN FETCH r.acessos
                WHERE u.matricula = :matricula
            """)
    Optional<Usuario> findByMatriculaComAcessos(String matricula);

    boolean existsByEmail(String email);

    @Query(value = "SELECT nextval('seq_matricula')", nativeQuery = true)
    Long gerarProximaMatricula();
}