package br.edu.ifpb.dac.pagamento.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {

    @Query(value = "SELECT c.limite_credito FROM cliente c WHERE c.id = :idCliente", nativeQuery = true)
    BigDecimal getLimiteDisponivelCliente(Long idCliente);

    @Modifying
    @Query(value = "UPDATE cliente SET limite_credito = (limite_credito - ?2) WHERE id = ?1", nativeQuery = true)
    void alterarLimiteCliente(Long idCliente, BigDecimal valor);

}
