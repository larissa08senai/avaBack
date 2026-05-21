package com.avaBack.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.avaBack.Entity.Aluno;



public interface AlunoRepository extends JpaRepository<Aluno, Long> {
	
	Aluno findByEmail(String email);

}
