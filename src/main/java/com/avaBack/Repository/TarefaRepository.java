package com.avaBack.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.avaBack.Entity.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{

}
