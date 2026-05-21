package com.avaBack.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Conquista {

	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY )
	private Long id;
	
	private String nome;
	
	private String descricao;
	
	private LocalDate dataCon;
	
	private String categoria;
	
	private double pontuacao;
	
	private String nivel;
}
