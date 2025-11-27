package com.ToDo.list.service;

import com.ToDo.list.dto.TarefaDTO;
import com.ToDo.list.entity.Status;
import com.ToDo.list.entity.Tarefa;
import com.ToDo.list.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public void criarTarefa(TarefaDTO dto) {
        Tarefa tarefa = new Tarefa(dto.getNome(), dto.getDescricao(), Status.PENDENTE);
        tarefaRepository.save(tarefa);
    }

    public void criarTarefa1(TarefaDTO dto) {
        Tarefa tarefa = new Tarefa(dto);
        tarefaRepository.save(tarefa);
    }

    public List<Tarefa> listarTarefas() {
        return tarefaRepository.findAll();
    }

    public Tarefa buscarTarefaPorId(Long id) {
        return tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
    }

    public void atualizarTarefa(Long id, TarefaDTO dto) {
        Tarefa tarefa = buscarTarefaPorId(id);
        tarefa.setNome(dto.getNome());
        tarefa.setDescricao(dto.getDescricao());
        tarefaRepository.save(tarefa);
    }

    public void deletarTarefa(Long id) {
        Tarefa tarefa = buscarTarefaPorId(id);
        tarefaRepository.delete(tarefa);
    }
}
