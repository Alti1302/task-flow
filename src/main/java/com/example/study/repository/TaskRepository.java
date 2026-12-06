package com.example.study.repository;

import com.example.study.model.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * REPOSITORY
 * Estende JpaRepository para operações CRUD e JpaSpecificationExecutor para JPA Specifications.
 */
@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, Long>, JpaSpecificationExecutor<TaskEntity> {

    Optional<TaskEntity> findByTitle(String title);
}
