package com.devtrio.tasks.repository;

import com.devtrio.tasks.entity.Task;
import com.devtrio.tasks.entity.TaskList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TaskListRepository extends JpaRepository<TaskList, UUID> {


}
