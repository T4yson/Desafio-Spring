package com.example.Desafio.controller;


import com.example.Desafio.dto.item_pedido.ItemPedidoRequisicaoDTO;
import com.example.Desafio.dto.item_pedido.ItemPedidoRespostaDTO;
import com.example.Desafio.service.ItemPedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/itens_pedido")
public class ItemPedidoController {

    private final ItemPedidoService service;

    public ItemPedidoController(ItemPedidoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ItemPedidoRespostaDTO> criarProduto(@RequestBody ItemPedidoRequisicaoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criarProduto(dto));
    }

    @GetMapping
    public ResponseEntity<List<ItemPedidoRespostaDTO>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemPedidoRespostaDTO> buscarPorId(@PathVariable Long id, @RequestBody ItemPedidoRequisicaoDTO dto) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemPedidoRespostaDTO> atualizar(@PathVariable Long id, @RequestBody ItemPedidoRequisicaoDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
