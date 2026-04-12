package com.developer.EventClean.infrastructure.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ResponseStatus(HttpStatus.PRECONDITION_FAILED) // Retorno do status do erro
    @ExceptionHandler(DuplicateEventException.class) // Fala qual o tipo de excecao o spring vai pegar
    public MessageError handleEventIdenticadorException(DuplicateEventException e){
        return new MessageError(e.getMessage(),HttpStatus.PRECONDITION_FAILED.name());
    }
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(EventNotFoundException.class)
    public MessageError notFindEventException(EventNotFoundException e){
        return new MessageError(e.getMessage(),HttpStatus.NOT_FOUND.name());
    }
}
