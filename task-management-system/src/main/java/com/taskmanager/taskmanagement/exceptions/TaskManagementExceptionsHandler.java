package com.taskmanager.taskmanagement.exceptions;

import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class TaskManagementExceptionsHandler {

    @ExceptionHandler(value = Exception.class)
    public final ResponseEntity<ErrorDetail> handleAllExceptions(Exception ex) throws Exception {
        ErrorDetail error = ErrorDetail.builder()
                .code(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .errorDetail("An Unexpected Error Occurs at Backend Level, See Logs of your project.")
                .timeStamp(LocalDateTime.now()).build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    @ExceptionHandler(value = TaskNotFoundException.class)
    public final ResponseEntity<ErrorDetail> handleTaskNotFoundException(TaskNotFoundException ex) throws  Exception {
        ErrorDetail error = ErrorDetail.builder()
                .code(HttpStatus.NOT_FOUND.value())
                .errorDetail(ex.getMessage())
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDetail> handleMethodArgumentNotValidException( MethodArgumentNotValidException ex) throws Exception{

        String errorMessages = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() +" : "+ error.getDefaultMessage())
                .findFirst()
                .orElse("Validation Fails");

        ErrorDetail detail = ErrorDetail.builder()
                .code(HttpStatus.BAD_REQUEST.value())
                .errorDetail(errorMessages)
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(detail);
    }

}
