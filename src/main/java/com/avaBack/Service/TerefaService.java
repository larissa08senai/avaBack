package com.avaBack.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.avaBack.Entity.Tarefa;
import com.avaBack.Repository.TarefaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TerefaService {

	private final TarefaRepository repository;
	
	public Tarefa cadastrar(Tarefa tarefa) {
		return repository.save(tarefa);
	}
	
	public List<Tarefa> listar(){
		return repository.findAll();
	}
	
	public Tarefa buscarId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
	}
	
	public Tarefa atualizar(Long id, Tarefa tarefa) {
		Tarefa tarefaExiste = buscarId(id);
		
		tarefaExiste.setNome(tarefa.getNome());
		tarefaExiste.setDescricao(tarefa.getDescricao());
		tarefaExiste.setMateria(tarefa.getMateria());
		tarefaExiste.setDataEntrega(tarefa.getDataEntrega());
		tarefaExiste.setPrioridade(tarefa.getPrioridade());
		tarefaExiste.setStatus(tarefa.getStatus());
		
		return repository.save(tarefaExiste);
	}
	
	public void deletar(Long id) {
		Tarefa tarefa = buscarId(id);
		
		repository.delete(tarefa);
	}
}
