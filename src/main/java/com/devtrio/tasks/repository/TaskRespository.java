package com.devtrio.tasks.repository;

import com.devtrio.tasks.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TaskRespository extends JpaRepository<Task, UUID> {

    List<Task> findByTaskListId(UUID id);
    Optional<Task> findByTaskListIdAndId(UUID taksListID, UUID id);
}
