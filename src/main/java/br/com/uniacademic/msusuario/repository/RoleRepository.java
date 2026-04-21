package br.com.uniacademic.msusuario.repository;

import br.com.uniacademic.msusuario.model.Role;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, String> {

    Optional<Role> findByRole(String role);



    @Query("""
       select distinct r
       from Role r
       left join fetch r.acessos
       """)
    List<Role> buscarRolesComAcessos();
}
