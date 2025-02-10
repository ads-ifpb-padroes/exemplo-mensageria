package br.edu.ifpb.dac.vendas.pagamento;

import java.io.Serializable;

public record PagamentoErroEvent(Long idVenda, String mensagem) implements Serializable {
}
