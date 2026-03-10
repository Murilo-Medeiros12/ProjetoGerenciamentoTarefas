package com.ProjetoGerenciamentoTarefas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table
public class Tarefas {
	
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private long id;
	
	@NotNull
	@NotBlank
	private String nome;
	
	@NotNull
	@NotBlank
	private String datalimiteExecucao;
	
	@NotNull
	@NotBlank
	private  String detalheTarefa;
	
	@NotNull
	@NotBlank
	private String statusTarefa;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDatalimiteExecucao() {
		return datalimiteExecucao;
	}

	public void setDatalimiteExecucao(String datalimiteExecucao) {
		this.datalimiteExecucao = datalimiteExecucao;
	}

	public String getDetalheTarefa() {
		return detalheTarefa;
	}

	public void setDetalheTarefa(String detalheTarefa) {
		this.detalheTarefa = detalheTarefa;
	}

	public String getStatusTarefa() {
		return statusTarefa;
	}

	public void setStatusTarefa(String statusTarefa) {
		this.statusTarefa = statusTarefa;
	}

	
}
