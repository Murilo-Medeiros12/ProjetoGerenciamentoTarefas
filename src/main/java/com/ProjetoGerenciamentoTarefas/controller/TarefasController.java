package com.ProjetoGerenciamentoTarefas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ProjetoGerenciamentoTarefas.entity.Tarefas;
import com.ProjetoGerenciamentoTarefas.repository.TarefasRepository;

@RestController
@RequestMapping("/tarefas")
public class TarefasController {

	 @Autowired
	    private TarefasRepository tarefasRepository;

	    @GetMapping("/{id}")
	    public ResponseEntity<Tarefas> buscarPorId(@PathVariable Long id) {
	        return tarefasRepository.findById(id)
	                .map(ResponseEntity::ok)
	                .orElse(ResponseEntity.notFound().build());
	    }

	    @GetMapping("/")
	    public ResponseEntity<List<Tarefas>> buscarTodas() {
	        List<Tarefas> tarefas = tarefasRepository.findAll();
	        return ResponseEntity.ok(tarefas);
	    }

	    @PostMapping("/")
	    public ResponseEntity<Tarefas> salvar(@RequestBody Tarefas tarefa) {
	        Tarefas novaTarefa = tarefasRepository.save(tarefa);
	        return ResponseEntity.status(HttpStatus.CREATED).body(novaTarefa);
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<Tarefas> atualizar(@PathVariable Long id, @RequestBody Tarefas tarefa) {
	        return tarefasRepository.findById(id).map(t -> {
	            t.setNome(tarefa.getNome());
	            t.setDatalimiteExecucao(tarefa.getDatalimiteExecucao());
	            t.setDetalheTarefa(tarefa.getDetalheTarefa());
	            t.setStatusTarefa(tarefa.getStatusTarefa());

	            Tarefas atualizada = tarefasRepository.save(t);
	            return ResponseEntity.ok(atualizada);
	        }).orElse(ResponseEntity.notFound().build());
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deletar(@PathVariable Long id) {
	        if (tarefasRepository.existsById(id)) {
	            tarefasRepository.deleteById(id);
	            return ResponseEntity.noContent().build();
	        }
	        return ResponseEntity.notFound().build();
	    }
}
