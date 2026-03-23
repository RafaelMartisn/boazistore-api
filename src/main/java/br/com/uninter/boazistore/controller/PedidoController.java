package br.com.uninter.boazistore.controller;

import br.com.uninter.boazistore.model.Pedido;
import br.com.uninter.boazistore.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository pedidoRepository;

    // POST - Registrar novo pedido
    @PostMapping
    public Pedido criar(@RequestBody Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    // GET - Listar todos os pedidos
    @GetMapping
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    // GET /{id} - Consultar pedido por ID
    @GetMapping("/{id}")
    public Pedido consultarPorId(@PathVariable Long id) {
        return pedidoRepository.findById(id).orElse(null);
    }

    // DELETE /{id} - Apagar um pedido
    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Long id) {
        pedidoRepository.deleteById(id);
    }
}