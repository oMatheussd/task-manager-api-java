package com.matheus.tarefas.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> tratarErroValidacao(MethodArgumentNotValidException exception) {

        String mensagem = exception.getBindingResult().getFieldError().getDefaultMessage();

        return ResponseEntity.badRequest().body(mensagem);
    }

    @ExceptionHandler(TarefaNaoEncontradaException.class)
    public ResponseEntity<String> TarefaNaoEncontrada(TarefaNaoEncontradaException exception) {

        String mensagem = exception.getMessage();

        return ResponseEntity.status(404).body(mensagem);
    }
}
