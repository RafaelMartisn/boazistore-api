package br.com.uninter.boazistore.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.math.BigDecimal;

@Entity
public class produto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal preco;
    
    private String nome;

    private boolean estoque;

    // Construtor vazio (obrigatório para o Spring/Hibernate)
    public produto() {
    }

    // Construtor com parâmetros
    public produto(String nome, BigDecimal preco, boolean estoque){
        this.estoque = estoque;
        this.preco = preco;
        this.nome = nome;
    }

    // Getters (Para o Spring conseguir LER os dados e devolver no GET)
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }
    public boolean isEstoque() { return estoque; } // Booleanos usam 'is' em vez de 'get'

    // Setters (Para o Spring conseguir SALVAR os dados do POST)
    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }
    public void setEstoque(boolean estoque) { this.estoque = estoque; }
}