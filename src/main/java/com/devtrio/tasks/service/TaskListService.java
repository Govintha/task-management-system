package com.devtrio.tasks.service;

import com.devtrio.tasks.dto.TaskListDTO;
import com.devtrio.tasks.entity.TaskList;
import org.springframework.scheduling.config.Task;

import java.util.List;
import java.util.UUID;

public interface TaskListService {

    List<TaskListDTO> listOfTaskList();
    TaskListDTO createTaskList(TaskListDTO taskListDTO);
    TaskListDTO getTaskList(UUID id);
    TaskListDTO updateTaskList(UUID taskListId,TaskListDTO taskListDTO);
    Void deteleTaskList(UUID id);
}
