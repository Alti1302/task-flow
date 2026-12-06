package com.example.study.specification;

import com.example.study.model.TaskEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

/**
 * JPA SPECIFICATION
 * Permite criar buscas dinâmicas baseadas em critérios flexíveis usando a Criteria API do JPA.
 */
public class TaskSpecification {

    public static Specification<TaskEntity> filterBy(String titleLike, Boolean completed) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Filtro por parte do título (LIKE)
            if (titleLike != null && !titleLike.trim().isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("title")),
                        "%" + titleLike.toLowerCase() + "%"
                ));
            }

            // Filtro por status de conclusão
            if (completed != null) {
                predicates.add(criteriaBuilder.equal(root.get("completed"), completed));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
