package br.edu.ifpb.dac.vendas.venda;

import br.edu.ifpb.dac.vendas.cliente.Cliente;
import br.edu.ifpb.dac.vendas.produto.Produto;

import java.util.List;

public record VendaRequestDTO(Long idCliente, List<Long> produtos) {

    public Venda toVenda() {
        Venda venda = new Venda();
        venda.setCliente(new Cliente(idCliente));
        venda.setProdutos(produtos.stream().map(Produto::new).toList());
        return venda;
    }

}
