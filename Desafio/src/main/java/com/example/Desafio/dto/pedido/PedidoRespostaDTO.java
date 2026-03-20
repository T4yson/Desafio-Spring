package com.example.Desafio.dto.pedido;

import com.example.Desafio.model.Pedido;
import java.time.LocalDateTime;

public record PedidoRespostaDTO(Long id, LocalDateTime dataPedido) {

    public PedidoRespostaDTO(Pedido pedido) {
        this(pedido.getId(), pedido.getDataPedido());
    }


}
