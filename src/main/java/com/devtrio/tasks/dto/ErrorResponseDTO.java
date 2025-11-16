package com.devtrio.tasks.dto;

public record ErrorResponseDTO(

         int status,
         String message,
         String details
) {
}
