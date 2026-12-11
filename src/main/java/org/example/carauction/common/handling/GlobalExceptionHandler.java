package org.example.carauction.common.handling;

import jakarta.persistence.EntityNotFoundException;
import org.example.carauction.common.exception.ResourceAlreadyExistsException;
import org.example.carauction.common.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionDTO handleResourceNotFoundException(EntityNotFoundException exception) {
        return new ExceptionDTO(exception.getMessage());
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ExceptionDTO handleResourceAlreadyExistsException(ResourceAlreadyExistsException ex) {
        return new ExceptionDTO(ex.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ExceptionDTO handleIllegalArgumentException(IllegalArgumentException exception) {
        return new ExceptionDTO(exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ExceptionDTO handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
        ValidationErrorDTO errorDTO = new ValidationErrorDTO();
        exception.getFieldErrors().forEach(fieldError -> {
            errorDTO.addViolation(fieldError.getField(), fieldError.getDefaultMessage());
        });
        return errorDTO;
    }

}
