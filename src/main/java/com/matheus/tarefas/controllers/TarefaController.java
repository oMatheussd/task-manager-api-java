package com.matheus.tarefas.controllers;

import com.matheus.tarefas.models.Tarefa;
import com.matheus.tarefas.services.TarefaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TarefaController {

    private final TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @GetMapping("/tarefas")
    public List<Tarefa> listarTarefas() {
        return tarefaService.listarTarefas();
    }

    @PostMapping("/tarefas")
    public Tarefa criarTarefa(@Valid @RequestBody Tarefa tarefa) {
        Tarefa novaTarefa = tarefaService.adicionarTarefa(tarefa);
        return tarefa;
    }

    @GetMapping("/tarefas/{id}")
    public Tarefa buscarPorId(@PathVariable Long id) {
        return tarefaService.buscarPorId(id);
    }

    @PutMapping("/tarefas/{id}")
    public Tarefa atualizarTarefa (
            @PathVariable Long id,
            @RequestBody Tarefa tarefa){
     return tarefaService.atualizarTarefa(id, tarefa);
    }

    @DeleteMapping("/tarefas/{id}")
    public boolean excluirTarefa(@PathVariable Long id) {
        return tarefaService.removerTarefa(id);
    }
}