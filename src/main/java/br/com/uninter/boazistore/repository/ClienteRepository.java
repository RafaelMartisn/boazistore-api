package br.com.uninter.boazistore.repository;

import br.com.uninter.boazistore.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
