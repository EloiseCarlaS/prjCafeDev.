package com.eloise.br.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.eloise.br.dto.ClienteRequestDTO;
import com.eloise.br.dto.ClienteResponseDTO;
import com.eloise.br.entities.Cliente;
import com.eloise.br.repositories.ClienteRepository;


@Service
public class ClienteService {
	
		private final ClienteRepository clienterepository;
		
		public ClienteService(ClienteRepository clienterepository) {
			this.clienterepository = clienterepository;
		}
		
		
		public ClienteResponseDTO salvar(ClienteRequestDTO dto) {
			
			Cliente cliente = new Cliente();
			cliente.setNome(dto.getNome());
			cliente.setEmail(dto.getEmail());
			

			Cliente salvo = clienterepository.save(cliente);
			
			return new ClienteResponseDTO(
					salvo.getId(),
					salvo.getNome(),
					salvo.getEmail()
					);
		}
		
		
		public ClienteResponseDTO buscarPorId(Long id) {
			Cliente cliente = clienterepository.findById(id).orElseThrow(()-> new RuntimeException("Cliente não encontrado"));
			
			return new ClienteResponseDTO (
				cliente.getId(),
				cliente.getNome(),
				cliente.getEmail()
				);
		}
		
		
		
		public List<ClienteResponseDTO> listar(){
			
			return clienterepository.findAll()
					.stream()//esse stream aq serve pra permitir que use diferentes operações para os dados (operações =  como modificar os dados)
					.map(cliente -> new ClienteResponseDTO( //faz com que converta o Cliente para ClienteDTO q ai na hora de o json responder ele responde certo dando nome,email,
							cliente.getId(),
							cliente.getNome(),
							cliente.getEmail()
							))
					.collect(Collectors.toList()); //Pega tudo que foi transformado e junta de novo em uma lista
		}
		
	}