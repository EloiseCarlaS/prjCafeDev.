package com.eloise.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eloise.br.entities.Pedido;

public interface PedidoRepository extends JpaRepository <Pedido, Long> {

}
