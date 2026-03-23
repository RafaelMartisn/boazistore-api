package br.com.uninter.boazistore.repository;

import br.com.uninter.boazistore.model.produto;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProdutoRepository extends JpaRepository <produto, Long> {

    
}

