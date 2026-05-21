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

import com.avaBack.Entity.Curso;
import com.avaBack.Service.CursoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/curso")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CursoController {

	private final CursoService service;
	
	@PostMapping("/cadastrar")
	public Curso cadastrar(@RequestBody Curso curso) {
		return service.cadastrar(curso);
	}
	
	@GetMapping
	public List<Curso> listar(){
		return service.listar();
	}
	
	@GetMapping("/{id}")
	public Curso BuscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	@PutMapping("/{id}")
	public Curso atulizar(@PathVariable Long id, @RequestBody Curso curso) {
		return service.atualizar(id, curso);
	}
	
	@DeleteMapping("/{id}")
	public String deletar (@PathVariable Long id) {
		service.deletar(id);
		
		return "Curso apagado";
	}
}
