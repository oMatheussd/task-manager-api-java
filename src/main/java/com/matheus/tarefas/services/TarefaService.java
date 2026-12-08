package com.matheus.tarefas.services;

import com.matheus.tarefas.exceptions.TarefaNaoEncontradaException;
import com.matheus.tarefas.models.Tarefa;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TarefaService {

    private Long proximoId = 1L;

    private List<Tarefa> tarefas = new ArrayList<>();

    public Tarefa adicionarTarefa(Tarefa tarefa) {
        tarefa.setId(proximoId);
        proximoId++;
        tarefas.add(tarefa);

        return tarefa;
    }

    public List<Tarefa> listarTarefas() {
        return tarefas;
    }

    public Tarefa buscarPorId(Long id){
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getId().equals(id)) {
                return tarefa;
            }
        }
        throw new TarefaNaoEncontradaException("Tarefa não encontrada.");
     }

     public Tarefa atualizarTarefa(Long id, Tarefa dadosAtualizados) {

        Tarefa tarefa = buscarPorId(id);

        tarefa.setDescricao(dadosAtualizados.getDescricao());
        tarefa.setConcluido(dadosAtualizados.getConcluido());
        return tarefa;
     }

    public boolean removerTarefa(Long id) {

        Tarefa tarefa = buscarPorId(id);

        tarefas.remove(tarefa);
        return true;

    }
}