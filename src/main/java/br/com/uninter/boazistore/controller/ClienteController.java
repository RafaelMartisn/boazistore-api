package br.com.uninter.boazistore.controller;

import br.com.uninter.boazistore.model.Cliente;
import br.com.uninter.boazistore.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/clientes")
public class ClienteController {
    

    @Autowired
    private ClienteRepository clienteRepository;

    @PostMapping
    public Cliente criar(@RequestBody Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @GetMapping
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    @GetMapping("/{id}")
    public Cliente consultarPorId(@PathVariable Long id) {
        // Vai no banco procurar o ID. Se não achar, não retorna nada (null)
        return clienteRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Long id) {
        clienteRepository.deleteById(id);
    }
}
