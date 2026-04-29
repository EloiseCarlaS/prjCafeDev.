package com.eloise.br.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eloise.br.entities.Cliente;

public interface ClienteRepository extends JpaRepository <Cliente, Long> {
	List <Cliente> findByNome(String nome);
}
