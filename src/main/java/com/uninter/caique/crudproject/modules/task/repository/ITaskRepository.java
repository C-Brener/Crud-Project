package com.uninter.caique.crudproject.modules.task.repository;

import com.uninter.caique.crudproject.modules.task.entities.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ITaskRepository extends JpaRepository<TaskEntity, UUID> {
    Optional<TaskEntity> findById(Long id);
}
