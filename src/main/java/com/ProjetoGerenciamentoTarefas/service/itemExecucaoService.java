package com.ProjetoGerenciamentoTarefas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ProjetoGerenciamentoTarefas.entity.itemExecucao;
import com.ProjetoGerenciamentoTarefas.repository.itemExecucaoRepository;

@Service
public class itemExecucaoService {

    @Autowired
    private itemExecucaoRepository itemExecucaoRepository;

    public List<itemExecucao> buscarTodos() {
        return itemExecucaoRepository.findAll();
    }

    public Optional<itemExecucao> buscarPorId(Long id) {
        return itemExecucaoRepository.findById(id);
    }

    public itemExecucao salvar(itemExecucao item) {
        return itemExecucaoRepository.save(item);
    }

    public void deletar(Long id) {
        itemExecucaoRepository.deleteById(id);
    }
}
