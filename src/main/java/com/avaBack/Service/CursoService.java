package com.avaBack.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.avaBack.Entity.Curso;
import com.avaBack.Repository.CursoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CursoService {

	private final CursoRepository repository;
	
	//NOVO CURSO
	public Curso cadastrar(Curso curso) {
		return repository.save(curso);
	}
	
	public List<Curso> listar(){
		return  repository.findAll();
	}
	
	public Curso buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException ("Curso não encontrado"));
	}
	
	public Curso atualizar(Long id, Curso curso) {
		Curso cursoExiste = buscarPorId(id);
		
		cursoExiste.setNome(curso.getNome());
		cursoExiste.setInstituicao(curso.getInstituicao());
		cursoExiste.setCargaHora(curso.getCargaHora());
		cursoExiste.setAre(curso.getAre());
		cursoExiste.setNivel(curso.getNivel());
		cursoExiste.setStatus(curso.getStatus());
		
		return repository.save(cursoExiste);
	}
	
	public void deletar(Long id) {
		Curso curso = buscarPorId(id);
		
		repository.delete(curso);
	}
}
