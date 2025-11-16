package com.devtrio.tasks.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Builder

public record TaskListDTO(

        UUID id,
        String title,
        String description,
        Integer count,
        Double progress,
        List<TaskDTO> tasks
) {


}
