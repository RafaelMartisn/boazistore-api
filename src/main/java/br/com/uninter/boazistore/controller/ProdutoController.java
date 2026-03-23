package br.com.uninter.boazistore.controller;

import br.com.uninter.boazistore.model.produto;
import br.com.uninter.boazistore.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    // POST - Cadastrar novo produto
    @PostMapping
    public produto criar(@RequestBody produto produto) {
        return produtoRepository.save(produto);
    }

    // GET - Listar todos os produtos
    @GetMapping
    public List<produto> listarTodos() {
        return produtoRepository.findAll();
    }

    // GET /{id} - Consultar produto por ID
    @GetMapping("/{id}")
    public produto consultarPorId(@PathVariable Long id) {
        return produtoRepository.findById(id).orElse(null);
    }

    // DELETE /{id} - Apagar um produto
    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Long id) {
        produtoRepository.deleteById(id);
    }
}