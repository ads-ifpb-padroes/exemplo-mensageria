package br.edu.ifpb.dac.vendas.venda;

import br.edu.ifpb.dac.vendas.cliente.Cliente;
import br.edu.ifpb.dac.vendas.cliente.ClienteRepository;
import br.edu.ifpb.dac.vendas.produto.Produto;
import br.edu.ifpb.dac.vendas.produto.ProdutoRepository;
import br.edu.ifpb.dac.vendas.pagamento.PagamentoRequestProducer;
import br.edu.ifpb.dac.vendas.venda.Venda.StatusPagamentoVenda;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VendaService {

    private final PagamentoRequestProducer pagamentoRequestProducer;

    private final VendaRepository vendaRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public VendaService(PagamentoRequestProducer pagamentoRequestProducer, VendaRepository vendaRepository, ClienteRepository clienteRepository, ProdutoRepository produtoRepository) {
        this.pagamentoRequestProducer = pagamentoRequestProducer;

        this.vendaRepository = vendaRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    public Venda registrarVenda(Venda novaVenda) {
        vendaRepository.saveAndFlush(novaVenda);
        Optional<Venda> optionalVenda = vendaRepository.findVendaById(novaVenda.getId());
        optionalVenda.ifPresentOrElse(pagamentoRequestProducer::registrarVendaParaPagamento, () -> {
            throw new RuntimeException("Venda não registrada");
        });
        return optionalVenda.get();
    }

    public Venda registrarVenda(VendaRequestDTO vendaRequestDTO) {
        Cliente cliente = clienteRepository.findById(vendaRequestDTO.idCliente()).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        List<Produto> produtos = produtoRepository.findAllByIdIn(vendaRequestDTO.produtos());
        if (produtos.isEmpty()) {
            throw new RuntimeException("Não há produtos com os IDs informados.");
        }
        Venda novaVenda = vendaRequestDTO.toVenda();
        novaVenda.setCliente(cliente);
        novaVenda.setProdutos(produtos);
        vendaRepository.saveAndFlush(novaVenda);
        pagamentoRequestProducer.registrarVendaParaPagamento(novaVenda);
        return novaVenda;
    }

    public void confirmarVenda(Long vendaId) {
        Optional<Venda> optionalVenda = vendaRepository.findVendaById(vendaId);
        optionalVenda.ifPresentOrElse(venda -> {
            venda.setStatusPagamentoVenda(StatusPagamentoVenda.APROVADO);
            vendaRepository.saveAndFlush(venda);
        }, () -> {
            throw new RuntimeException("Venda não encontrada");
        });
    }

    public void cancelarVenda(Long vendaId) {
        Optional<Venda> optionalVenda = vendaRepository.findVendaById(vendaId);
        optionalVenda.ifPresentOrElse(venda -> {
            venda.setStatusPagamentoVenda(StatusPagamentoVenda.REJEITADO);
            vendaRepository.saveAndFlush(venda);
        }, () -> {
            throw new RuntimeException("Venda não encontrada");
        });
    }


}
