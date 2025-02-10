package br.edu.ifpb.dac.vendas.pagamento;

import java.io.Serializable;

public record PagamentoSucessoEvent(Long idVenda) implements Serializable {
}
