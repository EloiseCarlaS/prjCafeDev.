package com.eloise.br.dto;

import java.time.LocalDate;

public class PedidoRequestDTO {

	    private String descricao;
	    private double valorTotal;
	    private LocalDate dataPedido;
	    private Long clienteId;

	    public String getDescricao() {
	        return descricao;
	    }

	    public void setDescricao(String descricao) {
	        this.descricao = descricao;
	    }

	    public double getValorTotal() {
	        return valorTotal;
	    }

	    public void setValorTotal(double valorTotal) {
	        this.valorTotal = valorTotal;
	    }

	    public LocalDate getDataPedido() {
	        return dataPedido;
	    }

	    public void setDataPedido(LocalDate dataPedido) {
	        this.dataPedido = dataPedido;
	    }

	    public Long getClienteId() {
	        return clienteId;
	    }

	    public void setClienteId(Long clienteId) {
	        this.clienteId = clienteId;
	    }
	}

