package br.edu.ifpb.dac.vendas.venda;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VendaRepository extends JpaRepository<Venda, Long> {

    Optional<Venda> findVendaById(Long id);

}
