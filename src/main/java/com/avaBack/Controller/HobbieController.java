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

import com.avaBack.Entity.Hobbie;
import com.avaBack.Service.HobbieService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/hobby")
@RequiredArgsConstructor
@CrossOrigin("*")
public class HobbieController {

	private final HobbieService service;
	
	@PostMapping("/cadastrar")
	public Hobbie cadastrar(@RequestBody Hobbie hobbie) {
		return service.cadastrar(hobbie);
	}
	
	@GetMapping
	public List<Hobbie> listar(){
		return service.listar();
	}
	
	@GetMapping("/{id}")
	public Hobbie BuscarId(@PathVariable Long id) {
		return service.buscarId(id);
	}
	
	@PutMapping("/{id}")
	public Hobbie atualizar(@PathVariable Long id , @RequestBody Hobbie hobbie) {
		return service.atualizar(id, hobbie);
	}
	
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		
		return "Hobbie apagado";
	}
}
