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

import com.avaBack.Entity.Conquista;
import com.avaBack.Service.ConquistaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/conquista")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ConquistaController {

	private final ConquistaService service;
	
	@PostMapping("/cadastrar")
	public Conquista cadastrar(@RequestBody Conquista conquista) {
		return service.cadastrar(conquista);
	}
	
	@GetMapping
	public List<Conquista> listar(){
		return service.listar();
	}
	
	@GetMapping("/{id}")
	public Conquista buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	@PutMapping("/{id}")
	public Conquista atualizar(@PathVariable Long id, @RequestBody Conquista conquista) {
		return service.atulizar(id, conquista);
	}
	
	@DeleteMapping("/{id}")
	public String deletar (@PathVariable Long id) {
		service.deletar(id);
		
		return "Conquista deletada";
	}
}
