package com.devtrio.tasks.mapper;

import com.devtrio.tasks.dto.TaskListDTO;
import com.devtrio.tasks.entity.TaskList;

public interface TaskListMapper {

    TaskList  fromDto(TaskListDTO taskListDto);
    TaskListDTO toDto(TaskList taskList);

}
