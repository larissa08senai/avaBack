package com.avaBack.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.avaBack.Entity.Hobbie;
import com.avaBack.Repository.HobbieRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HobbieService {

	private final HobbieRepository repository;
	
	public Hobbie cadastrar(Hobbie hobbie) {
		return repository.save(hobbie);
	}
	
	public List<Hobbie> listar(){
		return repository.findAll();
	}
	
	public Hobbie buscarId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException ("Hobbie não encontrado"));
	}
	
	public Hobbie atualizar(Long id, Hobbie hobbie) {
		Hobbie hobbieExiste = buscarId(id);
		
		hobbieExiste.setNome(hobbie.getNome());
		hobbieExiste.setCategoria(hobbie.getCategoria());
		hobbieExiste.setPlataforma(hobbie.getPlataforma());
		hobbieExiste.setTempoSem(hobbie.getTempoSem());
		hobbieExiste.setNivelHab(hobbie.getNivelHab());
		hobbieExiste.setStatus(hobbie.getStatus());
		
		return repository.save(hobbieExiste);
	}
	
	public void deletar(Long id) {
		Hobbie hobbie = buscarId(id);
		
		repository.delete(hobbie);
	}

}
