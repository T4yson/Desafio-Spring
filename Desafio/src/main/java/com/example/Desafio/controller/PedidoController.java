package com.example.Desafio.controller;

import com.example.Desafio.dto.pedido.PedidoRequisicaoDTO;
import com.example.Desafio.dto.pedido.PedidoRespostaDTO;
import com.example.Desafio.service.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PedidoRespostaDTO> criarPedido(@RequestBody(required = false) PedidoRequisicaoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.criarPedido(dto != null ? dto : new PedidoRequisicaoDTO()));
    }

    @GetMapping
    public ResponseEntity<List<PedidoRespostaDTO>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoRespostaDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PedidoRespostaDTO> atualizar(@PathVariable Long id, @RequestBody(required = false) PedidoRequisicaoDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto != null ? dto : new PedidoRequisicaoDTO()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
