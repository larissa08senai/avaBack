package com.avaBack.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.avaBack.Entity.Aluno;
import com.avaBack.Repository.AlunoRepository;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlunoService {

	private final AlunoRepository repository;
	
	private  Aluno alunoLogado;
	
	//CADASTRAR
	public Aluno cadastrar(Aluno aluno) {
		return repository.save(aluno);
	}
	
	//LOGIN
	
	public String login(Aluno aluno) {
		Aluno alunoBanco = repository.findByEmail(aluno.getEmail());
		
		if (alunoBanco == null) {
			return "Usuário não encontrado";
		}
		if (!alunoBanco.getSenha().equals(aluno.getSenha())) {
			return "Senha incorreta";
		}
		  alunoLogado = alunoBanco;
		
		return "Login realizado";
	}
	
	//LOGADO
	
	public Aluno logado() {
		return alunoLogado;
	}
	
	
	public List<Aluno> listar(){
		return repository.findAll();
	}
	
	public Aluno buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(()-> new RuntimeException("Aluno não encontrado"));
	}
	
	public Aluno atualizar(Long id, Aluno aluno) {
		Aluno alunoExistente = buscarPorId(id);
		
		alunoExistente.setNome(aluno.getNome());
		alunoExistente.setIdade(aluno.getIdade());
		alunoExistente.setEmail(aluno.getEmail());
		alunoExistente.setTelefone(aluno.getTelefone());
		alunoExistente.setTurma(aluno.getTurma());
		alunoExistente.setStatus(aluno.getStatus());
		
		return repository.save(alunoExistente);
	}
	
	public void deletar(Long id) {
		Aluno aluno = buscarPorId(id);
		
		repository.delete(aluno);
	}
}
