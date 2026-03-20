package com.example.Desafio.dto.item_pedido;

import java.math.BigDecimal;

public record ItemPedidoRequisicaoDTO(
        String nomeProduto,
        Integer quantidade,
        BigDecimal precoUnitario,
        Long idPedido
) {
}
