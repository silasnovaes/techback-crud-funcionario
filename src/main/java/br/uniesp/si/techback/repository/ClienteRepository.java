package br.uniesp.si.techback.repository;

import br.uniesp.si.techback.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}