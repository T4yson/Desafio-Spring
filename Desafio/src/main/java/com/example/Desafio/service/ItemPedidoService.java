package com.example.Desafio.service;

import com.example.Desafio.dto.item_pedido.ItemPedidoRequisicaoDTO;
import com.example.Desafio.dto.item_pedido.ItemPedidoRespostaDTO;
import com.example.Desafio.model.ItemPedido;
import com.example.Desafio.model.Pedido;
import com.example.Desafio.repository.ItemPedidoRepository;
import com.example.Desafio.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItemPedidoService {

    private final ItemPedidoRepository repository;
    private final PedidoRepository pedidoRepository;

    public ItemPedidoService(ItemPedidoRepository repository, PedidoRepository pedidorepository) {
        this.repository = repository;
        this.pedidoRepository = pedidorepository;
    }

    public ItemPedidoRespostaDTO criarProduto(ItemPedidoRequisicaoDTO dto) {
        Pedido pedido = pedidoRepository.findById(dto.idPedido())
                .orElseThrow(() -> new RuntimeException("Pedido não Encontrado: " + dto.idPedido()));

        ItemPedido item = new ItemPedido();
        item.setNomeProduto(dto.nomeProduto());
        item.setQuantidade(dto.quantidade());
        item.setPrecoUnitario(dto.precoUnitario());
        item.setPedido(pedido);

        return new ItemPedidoRespostaDTO(repository.save(item));
    }

    public List<ItemPedidoRespostaDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(ItemPedidoRespostaDTO::new)
                .collect(Collectors.toList());
    }

    public ItemPedidoRespostaDTO buscarPorId(Long id) {
        ItemPedido item = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item não Encontrado: " + id));

        return new ItemPedidoRespostaDTO(item);
    }

    public ItemPedidoRespostaDTO atualizar(Long id, ItemPedidoRequisicaoDTO dto) {
        ItemPedido item = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item não Encontrado: " + id));

        Pedido pedido = pedidoRepository.findById(dto.idPedido())
                .orElseThrow(() -> new RuntimeException("Item não Encontrado: " + dto.idPedido()));

        item.setNomeProduto(dto.nomeProduto());
        item.setQuantidade(dto.quantidade());
        item.setPrecoUnitario(dto.precoUnitario());
        item.setPedido(pedido);

        return new ItemPedidoRespostaDTO(repository.save(item));
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Item não Encontrado: " + id);
        }
        repository.deleteById(id);
    }
}
