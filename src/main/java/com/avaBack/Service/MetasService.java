package com.avaBack.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.avaBack.Entity.Metas;
import com.avaBack.Repository.MetasRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MetasService {

	private final MetasRepository repository;
	
	public Metas cadastrar(Metas metas) {
		return repository.save(metas);
	}
	
	public List< Metas> listar(){
		return repository.findAll();
	}
	
	public Metas buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Meta não encontrada"));
	}
	
	public Metas atualizar(Long id , Metas metas) {
		Metas metaExiste = buscarPorId(id);
		
		metaExiste.setNome(metas.getNome());
		metaExiste.setCategoria(metas.getCategoria());
		metaExiste.setDescricao(metas.getDescricao());
		metaExiste.setPrazo(metas.getPrazo());
		metaExiste.setProgresso(metas.getProgresso());
		metaExiste.setStatus(metas.getStatus());
		
		return repository.save(metaExiste);
	}
	
	public void deletar(Long id) {
		Metas metas =buscarPorId(id);
		
		repository.delete(metas);
	}
}
