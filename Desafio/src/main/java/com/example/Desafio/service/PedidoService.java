package com.example.Desafio.service;

import com.example.Desafio.dto.pedido.PedidoRequisicaoDTO;
import com.example.Desafio.dto.pedido.PedidoRespostaDTO;
import com.example.Desafio.model.Pedido;
import com.example.Desafio.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public PedidoRespostaDTO criarPedido(PedidoRequisicaoDTO dto) {
        Pedido pedido = new Pedido();
        pedido.setDataPedido(LocalDateTime.now());
        Pedido salvo = repository.save(pedido);
        return new PedidoRespostaDTO((salvo));
    }

    public List<PedidoRespostaDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(PedidoRespostaDTO::new)
                .collect(Collectors.toList());
    }

    public PedidoRespostaDTO buscarPorId(Long id) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não Encontrado: " + id));
        return new PedidoRespostaDTO(pedido);
    }

    public PedidoRespostaDTO atualizar(Long id, PedidoRequisicaoDTO dto) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não Encontrado: " + id));
        pedido.setDataPedido(LocalDateTime.now());
        return new PedidoRespostaDTO(repository.save(pedido));
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Pedido não Encontrado: " + id);
        }
        repository.deleteById(id);
    }
}
