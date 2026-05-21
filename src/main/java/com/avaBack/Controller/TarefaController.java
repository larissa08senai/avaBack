package com.avaBack.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.avaBack.Entity.Tarefa;
import com.avaBack.Service.TerefaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tarefa")
@RequiredArgsConstructor
@CrossOrigin("*")
public class TarefaController {

	private final TerefaService service;
	
	@PostMapping("/cadastrar")
	public Tarefa cadastrar(@RequestBody Tarefa tarefa) {
		return service.cadastrar(tarefa);
	}
	
	@GetMapping
	public List<Tarefa> listar(){
		return service.listar();
	}
	
	@GetMapping("/{id}")
	public Tarefa BuscarId(@PathVariable Long id) {
		return service.buscarId(id);
	}
	
	@PutMapping("/{id}")
	public Tarefa atualizar(@PathVariable Long id, @RequestBody Tarefa tarefa) {
		return service.atualizar(id, tarefa);
	}
	
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		
		return "Tarefa apagada";
	}
}
