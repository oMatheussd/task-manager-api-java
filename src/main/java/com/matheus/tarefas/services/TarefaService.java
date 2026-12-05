package com.matheus.tarefas.services;

import com.matheus.tarefas.models.Tarefa;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TarefaService {

    private List<Tarefa> tarefas = new ArrayList<>();

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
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
        return null;
     }

     public Tarefa atualizarTarefa(Long id, Tarefa dadosAtualizados) {

        for (Tarefa tarefa : tarefas) {

            if (tarefa.getId().equals(id)) {
                tarefa.setDescricao(dadosAtualizados.getDescricao());
                tarefa.setConcluido(dadosAtualizados.getConcluido());
                return tarefa;
            }
        }
        return null;
     }

    public boolean removerTarefa(Long id) {

        for (Tarefa tarefa : tarefas) {
            if (tarefa.getId().equals(id)) {
                tarefas.remove(tarefa);
                return true;
            }
        }
        return false;
    }
}