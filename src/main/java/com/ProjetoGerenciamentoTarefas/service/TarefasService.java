package com.ProjetoGerenciamentoTarefas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ProjetoGerenciamentoTarefas.entity.Tarefas;
import com.ProjetoGerenciamentoTarefas.repository.TarefasRepository;

@Service
public class TarefasService {
	 @Autowired
	    private TarefasRepository tarefasRepository;

	    public List<Tarefas> buscarTodas() {
	        return tarefasRepository.findAll();
	    }

	    public Optional<Tarefas> buscarPorId(Long id) {
	        return tarefasRepository.findById(id);
	    }

	    public Tarefas salvar(Tarefas tarefa) {
	        return tarefasRepository.save(tarefa);
	    }

	    public Tarefas atualizar(Long id, Tarefas tarefa) {
	        Tarefas t = tarefasRepository.findById(id).orElseThrow();
	        t.setNome(tarefa.getNome());
	        t.setDatalimiteExecucao(tarefa.getDatalimiteExecucao());
	        t.setDetalheTarefa(tarefa.getDetalheTarefa());
	        t.setStatusTarefa(tarefa.getStatusTarefa());

	        return tarefasRepository.save(t);
	    }

	    public void deletar(Long id) {
	        tarefasRepository.deleteById(id);
	    }
	}
