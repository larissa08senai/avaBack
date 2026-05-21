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

import com.avaBack.Entity.Aluno;
import com.avaBack.Service.AlunoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/aluno")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AlunoController {

	private final AlunoService service;
	
	@PostMapping("/cadastrar")
	public Aluno cadastrar(@RequestBody Aluno aluno) {
		return service.cadastrar(aluno);
	}
	
	
	@PostMapping("/login")
	public String login(@RequestBody Aluno aluno) {
		return service.login(aluno);
	}
	
	@GetMapping("/logado")
	public Aluno logado() {
		return service.logado();
	}

	
	@GetMapping
	public List<Aluno> listar(){
		return service.listar();
	}
	
	@GetMapping("/{id}")
	public Aluno buscarPoId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	@PutMapping("/{id}")
	public Aluno atualizar(@PathVariable Long id , @RequestBody Aluno aluno) {
		return service.atualizar(id, aluno);
	}
	
	@DeleteMapping("/{id}")
	public String deletar (@PathVariable Long id) {
		service.deletar(id);
		
		return "Aluno deletado com sucesso";
	}
}
