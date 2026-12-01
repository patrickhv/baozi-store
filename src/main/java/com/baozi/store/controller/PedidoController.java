package com.baozi.store.controller;

import com.baozi.store.model.Cliente;
import com.baozi.store.model.Pedido;
import com.baozi.store.model.Produto;
import com.baozi.store.repository.ClienteRepository;
import com.baozi.store.repository.PedidoRepository;
import com.baozi.store.repository.ProdutoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    // POST /pedidos -> cria um pedido
    // Exemplo de JSON: {"cliente": {"id": 1}, "produto": {"id": 1}, "quantidade": 10}
    @PostMapping
    public ResponseEntity<Object> criar(@Valid @RequestBody Pedido pedido) {
        // o @Valid garante que cliente, produto e quantidade vieram preenchidos,
        // mas ainda precisamos conferir se o cliente e o produto existem no banco
        if (pedido.getCliente().getId() == null || pedido.getProduto().getId() == null) {
            return ResponseEntity.badRequest().body("Informe o id do cliente e o id do produto.");
        }

        Optional<Cliente> cliente = clienteRepository.findById(pedido.getCliente().getId());
        if (cliente.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cliente não encontrado.");
        }

        Optional<Produto> produto = produtoRepository.findById(pedido.getProduto().getId());
        if (produto.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Produto não encontrado.");
        }

        // troca os objetos "só com id" pelos objetos completos vindos do banco
        pedido.setId(null);
        pedido.setCliente(cliente.get());
        pedido.setProduto(produto.get());

        Pedido salvo = pedidoRepository.save(pedido);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    // GET /pedidos -> lista todos
    @GetMapping
    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    // GET /pedidos/{id} -> consulta por id
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        Optional<Pedido> pedido = pedidoRepository.findById(id);
        if (pedido.isPresent()) {
            return ResponseEntity.ok(pedido.get());
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /pedidos/{id} -> apaga
    @DeleteMapping("/{id}")
    public ResponseEntity<String> apagar(@PathVariable Long id) {
        if (!pedidoRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pedido não encontrado.");
        }
        pedidoRepository.deleteById(id);
        return ResponseEntity.ok("Pedido " + id + " apagado com sucesso.");
    }
}
