package br.edu.ifpb.dac.vendas.pagamento;

import java.io.Serializable;
import java.math.BigDecimal;

public record VendaRegistradaEvent(Long idVenda, Long idCliente, BigDecimal valorTotal) implements Serializable {
}
