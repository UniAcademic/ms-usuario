package br.com.uniacademic.msusuario.repository;

import br.com.uniacademic.msusuario.model.Acesso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AcessoRepository extends JpaRepository<Acesso, String> {

    Optional<Acesso>findByAcesso(String acesso);
}
