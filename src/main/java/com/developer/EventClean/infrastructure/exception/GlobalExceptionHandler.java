package com.developer.EventClean.infrastructure.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ResponseStatus(HttpStatus.PRECONDITION_FAILED) // Retorno do status do erro
    @ExceptionHandler(EventIdentificandoException.class) // Fala qual o tipo de excecao o spring vai pegar
    public MessagemError handleEventIdenticadorException(EventIdentificandoException e){
        return new MessagemError(e.getMessage(),HttpStatus.PRECONDITION_FAILED.name());
    }
}
