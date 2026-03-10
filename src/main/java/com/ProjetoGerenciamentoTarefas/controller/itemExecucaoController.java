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

import com.ProjetoGerenciamentoTarefas.entity.itemExecucao;
import com.ProjetoGerenciamentoTarefas.repository.itemExecucaoRepository;

@RestController
@RequestMapping("/itemExecucao")
public class itemExecucaoController {

    @Autowired
    private itemExecucaoRepository itemExecucaoRepository;

    @GetMapping("/{id}")
    public ResponseEntity<itemExecucao> buscarPorId(@PathVariable Long id) {
        return itemExecucaoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/")
    public ResponseEntity<List<itemExecucao>> buscarTodos() {
        List<itemExecucao> itens = itemExecucaoRepository.findAll();
        return ResponseEntity.ok(itens);
    }

    @PostMapping("/")
    public ResponseEntity<itemExecucao> salvar(@RequestBody itemExecucao item) {
        itemExecucao novoItem = itemExecucaoRepository.save(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<itemExecucao> atualizar(@PathVariable Long id, @RequestBody itemExecucao item) {
        return itemExecucaoRepository.findById(id).map(i -> {

            i.setDescricao(item.getDescricao());
            i.setPercentual(item.getPercentual());
            i.setDataExecucao(item.getDataExecucao());

            itemExecucao atualizado = itemExecucaoRepository.save(i);
            return ResponseEntity.ok(atualizado);

        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (itemExecucaoRepository.existsById(id)) {
            itemExecucaoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
