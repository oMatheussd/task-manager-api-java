package com.matheus.tarefas.exceptions;

public class TarefaNaoEncontradaException extends RuntimeException{

    public TarefaNaoEncontradaException(String mensagem) {
        super(mensagem);
    }
}
