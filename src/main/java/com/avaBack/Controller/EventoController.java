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

import com.avaBack.Entity.Evento;
import com.avaBack.Service.EventoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/evento")
@RequiredArgsConstructor
@CrossOrigin("*")
public class EventoController {

	private final EventoService service;
	
	@PostMapping("/cadastrar")
	public Evento cadastrar(@RequestBody Evento evento) {
		return service.cadastrar(evento);
	}
	
	@GetMapping
	public List<Evento> listar(){
		return service.listar();
	}
	
	@GetMapping("/{id}")
	public Evento BuscarId(@PathVariable Long id) {
		return service.buscarId(id);
	}
	
	@PutMapping("/{id}")
	public Evento atualizar(@PathVariable Long id, @RequestBody Evento evento) {
		return service.atualizar(id, evento);
	}
	
	@DeleteMapping("/{id}")
	public String deletar(@PathVariable Long id) {
		service.deletar(id);
		
		return "Evento apagado";
	}
}
