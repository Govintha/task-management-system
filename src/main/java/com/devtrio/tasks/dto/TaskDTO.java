package com.devtrio.tasks.dto;

import com.devtrio.tasks.entity.TaskPriority;
import com.devtrio.tasks.entity.TaskStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record TaskDTO(
        UUID id,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        LocalDateTime dueDate
) {


}
