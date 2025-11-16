package com.devtrio.tasks.service;

import com.devtrio.tasks.dto.TaskDTO;

import java.util.List;
import java.util.UUID;

public interface TaskService {

     TaskDTO createTask(TaskDTO taskDTO);
     List<TaskDTO> getTaskList();
     TaskDTO getTask(UUID id);
     TaskDTO updateTask(UUID id,TaskDTO taskDto);
     void deleteTask(UUID id) ;
}
