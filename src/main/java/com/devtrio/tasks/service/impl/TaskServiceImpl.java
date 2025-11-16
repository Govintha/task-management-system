package com.devtrio.tasks.service.impl;

import com.devtrio.tasks.dto.TaskDTO;
import com.devtrio.tasks.entity.Task;
import com.devtrio.tasks.entity.TaskList;
import com.devtrio.tasks.mapper.TaskMapper;
import com.devtrio.tasks.repository.TaskRespository;
import com.devtrio.tasks.service.TaskService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRespository taskRespository;
    private final TaskMapper taskMapper;


    @Override
    public TaskDTO createTask(TaskDTO taskDTO) {
        Task task=taskMapper.fromDto(taskDTO);
        Task savedTask=taskRespository.save(task);
       return  taskMapper.toDto(savedTask);

    }

    @Override
    public List<TaskDTO> getTaskList() {
        return taskRespository.findAll().stream().map(taskMapper::toDto).toList();

    }

    @Override
    public TaskDTO getTask(UUID id) {
        return taskRespository.findById(id).map(taskMapper::toDto).orElseThrow(()-> new IllegalArgumentException("Task Not Found"));
    }

    @Override
    public TaskDTO updateTask(UUID id, TaskDTO taskDto) {

        if(id==null||taskDto.id()==null){
            throw new IllegalArgumentException("Task ID should not null");
        }

        if(!Objects.equals(id,taskDto.id())){
            throw new IllegalArgumentException("Changing TaskID not possible");
        }
        Task taskList= taskRespository.findById(id).orElseThrow(()-> new IllegalArgumentException("TaskList Not Found"));

        Task updatedData=taskMapper.fromDto(taskDto);
        Task savedData=taskRespository.save(updatedData);
        return taskMapper.toDto(savedData);
    }

    @Override
    public void deleteTask(UUID id) {
        taskRespository.deleteById(id);
    }
}
