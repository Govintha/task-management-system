package com.devtrio.tasks.service.impl;

import com.devtrio.tasks.dto.TaskListDTO;
import com.devtrio.tasks.entity.TaskList;
import com.devtrio.tasks.mapper.TaskListMapper;
import com.devtrio.tasks.repository.TaskListRepository;
import com.devtrio.tasks.service.TaskListService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@AllArgsConstructor
public class TaskListServiceImpl implements TaskListService {

    private final TaskListRepository taskListRepository;
    private final TaskListMapper mapper;
    @Override
    public List<TaskListDTO> listOfTaskList() {
        return taskListRepository.findAll().stream()
                .map(mapper::toDto).toList();
    }

    @Override
    public TaskListDTO createTaskList(TaskListDTO taskListDTO) {

        if(taskListDTO==null){
             throw new IllegalArgumentException("TaskList is Empty");
        }

        if(taskListDTO.id()!=null){
            throw new IllegalArgumentException("TaskList alread has is id");
        }

        TaskList taskList=mapper.fromDto(taskListDTO);
        TaskList savedData =taskListRepository.save(taskList);

        return mapper.toDto(savedData);
    }

    @Override
    public TaskListDTO getTaskList(UUID id) {

        return taskListRepository
                .findById(id)
                .map(mapper::toDto)
                .orElseThrow(()-> new IllegalArgumentException("TaskList Not Found"));
    }

    @Override
    public TaskListDTO updateTaskList(UUID taskListId, TaskListDTO taskListDTO) {

        if(taskListId==null||taskListDTO.id()==null){
             throw new IllegalArgumentException("Task ID should not null");
        }

        if(!Objects.equals(taskListId,taskListDTO.id())){
            throw new IllegalArgumentException("Changing TaskID not possible");
        }
        TaskList taskList= taskListRepository.findById(taskListId).orElseThrow(()-> new IllegalArgumentException("TaskList Not Found"));

        TaskList updatedData=mapper.fromDto(taskListDTO);
        TaskList savedData=taskListRepository.save(updatedData);
        return mapper.toDto(savedData);
    }

    @Override
    public Void deteleTaskList(UUID id) {
        TaskList taskList=taskListRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("TaskListNot Found"));
        taskListRepository.delete(taskList);
        return null;
    }
}
