package com.eloise.br.dto;

import java.time.LocalDate;

public class PedidoResponseDTO {

	    private Long id;
	    private String descricao;
	    private double valorTotal;
	    private LocalDate dataPedido;
	    private String nomeCliente;

	    public PedidoResponseDTO(Long id, String descricao, double valorTotal, LocalDate dataPedido, String nomeCliente) {
	        this.id = id;
	        this.descricao = descricao;
	        this.valorTotal = valorTotal;
	        this.dataPedido = dataPedido;
	        this.nomeCliente = nomeCliente;
	    }

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getDescricao() {
			return descricao;
		}

		public void setDescricao(String descricao) {
			this.descricao = descricao;
		}

		public Double getValorTotal() {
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

		public String getNomeCliente() {
			return nomeCliente;
		}

		public void setNomeCliente(String nomeCliente) {
			this.nomeCliente = nomeCliente;
		}

	   
	}

