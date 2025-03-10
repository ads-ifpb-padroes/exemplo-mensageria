package br.edu.ifpb.dac.vendas.venda;

import br.edu.ifpb.dac.vendas.cliente.Cliente;
import br.edu.ifpb.dac.vendas.produto.Produto;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Transient;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.List;

@Entity
public class Venda implements Serializable {

    public enum StatusPagamentoVenda {
        PENDENTE, APROVADO, REJEITADO;
    }

    @Id
    @SequenceGenerator(name = "venda_seq", sequenceName = "venda_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "venda_seq")
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    private Cliente cliente;

    @OneToMany(fetch = FetchType.LAZY)
    private List<Produto> produtos = new LinkedList<>();

    @Enumerated(EnumType.STRING)
    private StatusPagamentoVenda statusPagamentoVenda = StatusPagamentoVenda.PENDENTE;

    public Venda() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }

    public StatusPagamentoVenda getStatusPagamentoVenda() {
        return statusPagamentoVenda;
    }

    public void setStatusPagamentoVenda(StatusPagamentoVenda statusPagamentoVenda) {
        this.statusPagamentoVenda = statusPagamentoVenda;
    }

    @Transient
    public BigDecimal getValorTotal() {
        return produtos.stream()
                .map(Produto::getPreco)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public String toString() {
        return "{"
                + "        \"id\":\"" + id + "\""
                + ",         \"cliente\":" + cliente
                + ",         \"produtos\":" + produtos
                + "}";
    }
}
