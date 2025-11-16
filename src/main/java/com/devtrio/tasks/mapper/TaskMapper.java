package com.devtrio.tasks.mapper;

import com.devtrio.tasks.dto.TaskDTO;
import com.devtrio.tasks.entity.Task;

public interface TaskMapper {

    Task fromDto(TaskDTO taskDto);

    TaskDTO toDto(Task task);
}
