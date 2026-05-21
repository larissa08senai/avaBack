package com.avaBack.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.avaBack.Entity.Evento;
import com.avaBack.Repository.EventoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventoService {

	private final EventoRepository repository;
	
	public Evento cadastrar(Evento evento) {
		return repository.save(evento);
	}
	
	public List<Evento> listar(){
		return repository.findAll();
	}
	
	public Evento buscarId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Evento não encontrado"));
	}
	
	public Evento atualizar(Long id , Evento evento) {
		Evento eventoExiste = buscarId(id);
		
		eventoExiste.setNome(evento.getNome());
		eventoExiste.setDescricao(evento.getDescricao());
		eventoExiste.setLocal(evento.getLocal());
		eventoExiste.setData(evento.getData());
		eventoExiste.setHora(evento.getHora());
		eventoExiste.setTipo(evento.getTipo());
		
		return repository.save(eventoExiste);
	}
	
	public void deletar(Long id) {
		Evento evento =buscarId(id);
		
		repository.delete(evento);
	}
}
