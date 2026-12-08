package com.matheus.tarefas.controllers;

import com.matheus.tarefas.models.Tarefa;
import com.matheus.tarefas.services.TarefaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TarefaController {

    private final TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @GetMapping("/tarefas")
    public ResponseEntity<List<Tarefa>> listarTarefas() {
        return ResponseEntity.ok(tarefaService.listarTarefas());
    }

    @GetMapping("/tarefas/{id}")
    public ResponseEntity<Tarefa> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(tarefaService.buscarPorId(id));
    }

    @PostMapping("/tarefas")
    public ResponseEntity<Tarefa> criarTarefa(@Valid @RequestBody Tarefa tarefa) {
        Tarefa novaTarefa = tarefaService.adicionarTarefa(tarefa);
        return ResponseEntity.status(201).body(novaTarefa);
    }

    @PutMapping("/tarefas/{id}")
    public ResponseEntity<Tarefa> atualizarTarefa (
            @PathVariable Long id,
            @RequestBody Tarefa tarefa){
     return ResponseEntity.ok(tarefaService.atualizarTarefa(id, tarefa));
    }

    @DeleteMapping("/tarefas/{id}")
    public ResponseEntity<Void> excluirTarefa(@PathVariable Long id) {
         tarefaService.removerTarefa(id);

        return ResponseEntity.noContent().build();
    }
}