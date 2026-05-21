package com.avaBack.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.avaBack.Entity.Conquista;
import com.avaBack.Repository.ConquistaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ConquistaService {
	
	private final ConquistaRepository repository;
	
	
	//NOVA CONQUISTA
	public Conquista cadastrar(Conquista conquista) {
		return repository.save(conquista);
		
		
				
	}
	//CONQUISTAS
	
	public List<Conquista> listar(){
		return repository.findAll();
	}
	
	public Conquista buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Conquista não encontrada"));
	}
	
	public Conquista atulizar(Long id , Conquista conquista) {
		Conquista conquistaExiste = buscarPorId(id);
		
		conquistaExiste.setNome(conquista.getNome());
		conquistaExiste.setDescricao(conquista.getDescricao());
		conquistaExiste.setDataCon(conquista.getDataCon());
		conquistaExiste.setCategoria(conquista.getCategoria());
		conquistaExiste.setPontuacao(conquista.getPontuacao());
		conquistaExiste.setNivel(conquista.getNivel());
		
		return repository.save(conquistaExiste);
	}
	
	public void deletar(Long id) {
		Conquista conquista =buscarPorId(id);
		
		repository.delete(conquista);
	}
}
