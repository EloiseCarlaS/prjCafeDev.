package com.eloise.br.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.eloise.br.dto.PedidoRequestDTO;
import com.eloise.br.dto.PedidoResponseDTO;
import com.eloise.br.entities.Cliente;
import com.eloise.br.entities.Pedido;
import com.eloise.br.repositories.ClienteRepository;
import com.eloise.br.repositories.PedidoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;

    public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
    }

    //SALVAR PEDIDO
    public PedidoResponseDTO salvar(PedidoRequestDTO dto) {

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
            .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Pedido pedido = new Pedido();
        pedido.setDescricao(dto.getDescricao());
        pedido.setValorTotal(dto.getValorTotal());
        pedido.setDataPedido(dto.getDataPedido());
        pedido.setCliente(cliente);

        Pedido salvo = pedidoRepository.save(pedido);

        return new PedidoResponseDTO(
            salvo.getId(),
            salvo.getDescricao(),
            salvo.getValorTotal(),
            salvo.getDataPedido(),
            cliente.getNome()
        );
    }

    // 🔹 BUSCAR POR ID
    public PedidoResponseDTO buscarPorId(Long id) {

        Pedido pedido = pedidoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        return new PedidoResponseDTO(
            pedido.getId(),
            pedido.getDescricao(),
            pedido.getValorTotal(),
            pedido.getDataPedido(),
            pedido.getCliente().getNome()
        );
    }

    // 🔹 LISTAR TODOS
    public List<PedidoResponseDTO> listar() {

        return pedidoRepository.findAll()
            .stream()
            .map(pedido -> new PedidoResponseDTO(
                pedido.getId(),
                pedido.getDescricao(),
                pedido.getValorTotal(),
                pedido.getDataPedido(),
                pedido.getCliente().getNome()
            ))
            .collect(Collectors.toList());
    }
}
