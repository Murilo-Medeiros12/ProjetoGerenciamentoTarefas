package com.ProjetoGerenciamentoTarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProjetoGerenciamentoTarefas.entity.Tarefas;

public interface TarefasRepository extends JpaRepository<Tarefas,Long> {

}
