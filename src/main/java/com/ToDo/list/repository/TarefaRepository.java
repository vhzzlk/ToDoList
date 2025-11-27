package com.ToDo.list.repository;

import com.ToDo.list.entity.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository  extends JpaRepository<Tarefa, Long> {

}
