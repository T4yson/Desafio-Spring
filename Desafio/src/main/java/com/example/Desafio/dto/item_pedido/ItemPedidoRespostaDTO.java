package com.example.Desafio.dto.item_pedido;

import com.example.Desafio.model.ItemPedido;

public record ItemPedidoRespostaDTO(
        Long id,
        String nomeProduto,
        Integer quantidade,
        Long idPedido
) {
    public ItemPedidoRespostaDTO(ItemPedido item) {
        this(
                item.getId(),
                item.getNomeProduto(),
                item.getQuantidade(),
                item.getPedido().getId()
        );
    }
}
