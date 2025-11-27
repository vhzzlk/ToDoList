package com.ToDo.list.dto;

import com.ToDo.list.entity.Status;
import com.ToDo.list.entity.Tarefa;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public class TarefaDTO {

    private long id;
    @NotBlank(message = "Digite um nome valido")
    private String nome;
    @NotBlank(message = "Digite um nome valido")
    private String descricao;
    
    private Status status;
    
    private LocalDate dtInicio;
    
    private LocalDate dtFim;
    
    public TarefaDTO() {
    }

    public TarefaDTO(Tarefa tarefa) {

        this.nome = tarefa.getNome();
        this.descricao = tarefa.getDescricao();
        this.status = tarefa.getStatus();
        this.dtInicio = tarefa.getDtInicio();
        this.dtFim = tarefa.getDtFim();

    }

    public TarefaDTO( String nome, String descricao, Status status, LocalDate dtInicio, LocalDate dtFim) {

        this.nome = nome;
        this.descricao = descricao;
        this.status = status;
        this.dtInicio = dtInicio;
        this.dtFim = dtFim;
    }

    public @NotBlank String getNome() {
        return nome;
    }

    public void setNome(@NotBlank String nome) {
        this.nome = nome;
    }

    public @NotBlank String getDescricao() {
        return descricao;
    }

    public void setDescricao(@NotBlank String descricao) {
        this.descricao = descricao;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getDtInicio() {
        return dtInicio;
    }

    public void setDtInicio(LocalDate dtInicio) {
        this.dtInicio = dtInicio;
    }

    public LocalDate getDtFim() {
        return dtFim;
    }

    public void setDtFim(LocalDate dtFim) {
        this.dtFim = dtFim;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
