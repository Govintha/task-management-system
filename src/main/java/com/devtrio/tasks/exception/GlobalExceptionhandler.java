package com.devtrio.tasks.exception;

import com.devtrio.tasks.dto.ErrorResponseDTO;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionhandler {

    @ExceptionHandler({IllegalArgumentException.class})
    public ResponseEntity<ErrorResponseDTO> handleException(
            RuntimeException runtimeException, WebRequest request
            ){

        ErrorResponseDTO errorResponseDTO=new ErrorResponseDTO(
                HttpStatus.BAD_REQUEST.value(),
                runtimeException.getMessage(),
                request.getDescription(false)
        );

        return new ResponseEntity<>(errorResponseDTO,HttpStatus.BAD_REQUEST);
    }

}
