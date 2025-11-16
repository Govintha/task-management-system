package com.devtrio.tasks.mapper.impl;

import com.devtrio.tasks.dto.TaskDTO;
import com.devtrio.tasks.entity.Task;
import com.devtrio.tasks.mapper.TaskMapper;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImpl implements TaskMapper {


    @Override
    public Task fromDto(TaskDTO taskDto) {
        return Task.builder()
                .title(taskDto.title())
                .dueDate(taskDto.dueDate())
                .id(taskDto.id())
                .description(taskDto.description())
                .status(taskDto.status())
                .priority(taskDto.priority())
                .build();


    }

    @Override
    public TaskDTO toDto(Task task) {
        return TaskDTO.builder()
                .title(task.getTitle())
                .dueDate(task.getDueDate())
                .id(task.getId())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .build();
    }
}
