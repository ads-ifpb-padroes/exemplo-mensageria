package br.edu.ifpb.dac.vendas.venda;

import br.edu.ifpb.dac.vendas.cliente.Cliente;
import br.edu.ifpb.dac.vendas.produto.Produto;

import java.time.LocalDateTime;
import java.util.List;

public record VendaResponseDTO(Long idVenda, LocalDateTime horaRegistro, String mensagem, Cliente cliente, List<Produto> produtos) {
}
