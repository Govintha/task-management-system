package com.devtrio.tasks.mapper.impl;

import com.devtrio.tasks.dto.TaskListDTO;
import com.devtrio.tasks.entity.Task;
import com.devtrio.tasks.entity.TaskList;
import com.devtrio.tasks.entity.TaskStatus;
import com.devtrio.tasks.mapper.TaskListMapper;
import com.devtrio.tasks.mapper.TaskMapper;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TaskListMapperImpl implements TaskListMapper {

    private final TaskMapper taskMapper;

    @Override
    public TaskList fromDto(TaskListDTO taskListDto) {
        return TaskList.builder()
                .id(taskListDto.id())
                .title(taskListDto.title())
                .description(taskListDto.description())
                .tasks(
                        Optional.ofNullable(taskListDto.tasks()).
                         map(task->task.stream()
                                 .map(taskMapper::fromDto)
                                 .toList()).orElse(null)
                ).build();

    }

    @Override
    public TaskListDTO toDto(TaskList taskList) {
        return TaskListDTO.builder()
                .id(taskList.getId())
                .title(taskList.getTitle())
                .description(taskList.getDescription())
                .tasks(
                        Optional.ofNullable(taskList.getTasks())
                                .map(task->task.stream().map(taskMapper::toDto).toList()).orElse(null)
                ).count(
                        Optional.ofNullable(taskList.getTasks())
                                .map(List::size).orElse(0)
                ).progress(calculateTaskListPercentage(taskList.getTasks()))

                .build();

    }

    private Double calculateTaskListPercentage(List<Task> taskList){

         if(taskList==null) return null;

        long count = taskList.stream().filter(task -> task.getStatus() == TaskStatus.CLOSED).count();

        return (double) count/taskList.size();
    }
}
