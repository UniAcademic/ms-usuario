package br.com.uniacademic.msusuario.repository.specification;

import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioFiltro;
import br.com.uniacademic.msusuario.model.Usuario;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class UsuarioSpecification {

    private UsuarioSpecification() {
    }

    public static Specification<Usuario> filtrar(final UsuarioFiltro filtro) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filtro == null) {
                return criteriaBuilder.and(predicates.toArray(Predicate[]::new));
            }

            adicionarLikeIgnoreCase(predicates, criteriaBuilder, root.get("nome"), filtro.nome());
            adicionarLikeIgnoreCase(predicates, criteriaBuilder, root.get("matricula"), filtro.matricula());
            adicionarLikeIgnoreCase(predicates, criteriaBuilder, root.get("email"), filtro.email());

            return criteriaBuilder.and(predicates.toArray(Predicate[]::new));
        };
    }

    private static void adicionarLikeIgnoreCase(
            final List<Predicate> predicates,
            final CriteriaBuilder criteriaBuilder,
            final Expression<String> expression,
            final String valor
    ) {
        if (valor == null || valor.isBlank()) {
            return;
        }

        String valorNormalizado = "%" + valor.trim().toLowerCase(Locale.ROOT) + "%";
        predicates.add(criteriaBuilder.like(criteriaBuilder.lower(expression), valorNormalizado));
    }
}
